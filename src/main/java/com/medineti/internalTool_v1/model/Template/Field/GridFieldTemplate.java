package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.*;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.GridFieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class GridFieldTemplate extends FieldTemplate{

    private int numRows ;
    private int numColums ;

    @OneToMany(mappedBy = "parentGrid" , cascade = CascadeType.ALL , orphanRemoval = true)
    List<GridColumnTemplate> columns = new ArrayList<>();

    @OneToMany(
            mappedBy = "parentGrid",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    List<GridCellTemplate> cells = new ArrayList<>();

    @OneToMany(
            mappedBy = "parentGrid",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<GridCondition> gridConditions = new ArrayList<>();

    public GridFieldTemplate(GridFieldTemplateRequest request){
            // set the basic values
            super(request);

            // set Grid values
        this.setNumRows(request.numRows());
        this.setNumColums(request.numColumns());

        int displayOrder = 0 ;
        // set the columns
        List<GridColumnTemplate> newColumns = new ArrayList<>();
        for (GridColumnTemplateRequest columnTemplateRequest : request.columns()){
            GridColumnTemplate column = new GridColumnTemplate(columnTemplateRequest) ;
            column.setDisplayOrder(displayOrder++);
            column.setParentGrid(this);

            newColumns.add(column) ;
        }

        this.setColumns(newColumns);

        // set the cells
        List<GridCellTemplate> newCells = new ArrayList<>() ;
        for (GridCellTemplateRequest gridCellTemplateRequest : request.cells()){
            GridCellTemplate cell = new GridCellTemplate(gridCellTemplateRequest) ;

            // set the parentGrid in cell
            cell.setParentGrid(this);

            // set the parentColumn  in cell
            // GridCellTemplateRequest has parentColumnId

            for(GridColumnTemplate column : this.getColumns()){
                if(Objects.equals(column.getColumnId(), gridCellTemplateRequest.parentColumnId())){
                    cell.setParentColumn(column);
                    break ;
                }
            }

            newCells.add(cell) ;
        }

        this.setCells(newCells);

        // set the conditions
        List<GridCondition> newGridConditions = new ArrayList<>() ;
        for (GridConditionRequest gridConditionRequest : request.gridConditions()){
            GridCondition newGridCondition = new GridCondition(gridConditionRequest) ;

            // set parent grid
            newGridCondition.setParentGrid(this);

            // set sourceColumn
            for(GridColumnTemplate column : this.getColumns()){
                if(Objects.equals(column.getColumnId(), gridConditionRequest.sourceColumnId())){
                    newGridCondition.setSourceColumn(column);
                    break ;
                }
            }

            // set target column
            for(GridColumnTemplate column : this.getColumns()){
                if(Objects.equals(column.getColumnId(), gridConditionRequest.targetColumnId())){
                    newGridCondition.setTargetColumn(column);
                    break ;
                }
            }

            newGridConditions.add(newGridCondition);
        }

        this.setGridConditions(newGridConditions);
    }

    @Override
    public FieldTemplateResponse toResponse() {
        return new GridFieldTemplateResponse(this);
    }

    @Override
    public Field createField(FieldRequest request) throws InvalidFieldDataException {
        return null;
    }
}
