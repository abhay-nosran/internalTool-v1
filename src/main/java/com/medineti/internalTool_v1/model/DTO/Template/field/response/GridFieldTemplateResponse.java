package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.GridCellTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridColumnTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridCondition;
import com.medineti.internalTool_v1.model.Template.Field.GridFieldTemplate;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class GridFieldTemplateResponse extends  FieldTemplateResponse{

    private int numRows ;
    private int numColumns ;

    private List<GridColumnTemplateResponse> columns ;
    private List<GridCellTemplateResponse> cells ;

    private List<GridConditionResponse> gridConditions ;

    @Override
    public FieldType getType() {
        return FieldType.GRID;
    }

    public GridFieldTemplateResponse(GridFieldTemplate gridFieldTemplate){

        super(gridFieldTemplate);

        this.setNumRows(gridFieldTemplate.getNumRows());
        this.setNumColumns(gridFieldTemplate.getNumColums());

        // set columns
        List<GridColumnTemplateResponse> newColumns = new ArrayList<>();

        for(GridColumnTemplate gridColumnTemplate : gridFieldTemplate.getColumns()){
            newColumns.add(gridColumnTemplate.toResponse()) ;
        }
        this.setColumns(newColumns);

        // set cells
        List<GridCellTemplateResponse> newCells = new ArrayList<>();
        for (GridCellTemplate gridCellTemplate : gridFieldTemplate.getCells()){
            newCells.add(gridCellTemplate.toResponse());
        }
        this.setCells(newCells);

        // set conditions
        List<GridConditionResponse> newConditions = new ArrayList<>();
        for (GridCondition gridCondition : gridFieldTemplate.getGridConditions()){
            newConditions.add(gridCondition.toResponse()) ;
        }
        this.setGridConditions(newConditions);
    }

}
