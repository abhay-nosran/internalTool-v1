package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.TableColumnTemplate;
import com.medineti.internalTool_v1.model.Template.Field.TableFieldTemplate;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class TableFieldTemplateResponse extends FieldTemplateResponse{

    private boolean allowAddRows;

    private boolean allowDeleteRows;

    private boolean allowExcelImport;

    private boolean allowTemplateDownload;

    private List<TableColumnTemplateResponse> columns ;

    public TableFieldTemplateResponse(TableFieldTemplate tableFieldTemplate){

        super(tableFieldTemplate);

        this.setAllowAddRows(tableFieldTemplate.isAllowAddRows());
        this.setAllowDeleteRows(tableFieldTemplate.isAllowDeleteRows());
        this.setAllowTemplateDownload(tableFieldTemplate.isAllowTemplateDownload());
        this.setAllowTemplateDownload(tableFieldTemplate.isAllowTemplateDownload());

        List<TableColumnTemplateResponse> newColumns = new ArrayList<>() ;

        for (TableColumnTemplate tableColumnTemplate : tableFieldTemplate.getColumns()){
            newColumns.add(tableColumnTemplate.toResponse()) ;
        }

        this.setColumns(newColumns);

    }
    @Override
    public FieldType getType() {
        return FieldType.TABLE;
    }
}
