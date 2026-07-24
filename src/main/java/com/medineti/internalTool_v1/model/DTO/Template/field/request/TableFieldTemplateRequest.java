package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;

public record TableFieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        boolean required,

        boolean allowAddRows,
        boolean allowDeleteRows,
        boolean allowExcelImport,
        boolean allowTemplateDownload,

        List<TableColumnRequest> columns,

        List<FieldConditionRequest> conditions

) implements FieldTemplateRequest {

    @Override
    public FieldType type() {
        return FieldType.TABLE;
    }
}
//        List<TableRowRequest> rows,
