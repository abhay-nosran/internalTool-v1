package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.TableColumnRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.TableFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.TableFieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class TableFieldTemplate extends FieldTemplate {

    // features like {allowAddRows , allowDeleteRows , allowExcelImport  ,allowTemplateDownload} are only to tell the forntend what to do

    // New Rows can be Added by the user
    private boolean allowAddRows;

    private boolean allowDeleteRows;

    private boolean allowExcelImport;

    private boolean allowTemplateDownload;

    @OneToMany(
            mappedBy = "tableField",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<TableColumnTemplate> columns = new ArrayList<>();

    public TableFieldTemplate(TableFieldTemplateRequest request){

        super(request) ;

        this.setAllowAddRows(request.allowAddRows());
        this.setAllowDeleteRows(request.allowDeleteRows());
        this.setAllowTemplateDownload(request.allowTemplateDownload());
        this.setAllowExcelImport(request.allowExcelImport());

        int displayOrder = 0 ;
        List<TableColumnTemplate> newColumns= new ArrayList<>() ;
        // generate columns
        for(TableColumnRequest tableColumnRequest : request.columns()){

            TableColumnTemplate tableColumnTemplate = new TableColumnTemplate(tableColumnRequest) ;
            tableColumnTemplate.setTableField(this);
            tableColumnTemplate.setDisplayOrder(displayOrder++);
            newColumns.add(tableColumnTemplate) ;
        }

        this.setColumns(newColumns);

//        displayOrder = 0 ;
//        List<TableRowTemplate> newRows= new ArrayList<>() ;
//        // generate columns
//        for(TableColumnRequest tableColumnRequest : request.columns()){
//
//            TableRowTemplate tableRowTemplate = new TableRowTemplate(tableColumnRequest) ;
//            tableRowTemplate.setTableField(this);
//            tableRowTemplate.setDisplayOrder(displayOrder++);
//            newRows.add(tableRowTemplate) ;
//        }
//
//        this.setFixedRows(newRows);


    }


    @Override
    public FieldTemplateResponse toResponse() {
        return new TableFieldTemplateResponse(this);
    }

    @Override
    public Field createField(FieldRequest request) throws InvalidFieldDataException {
        return null;
    }
}
