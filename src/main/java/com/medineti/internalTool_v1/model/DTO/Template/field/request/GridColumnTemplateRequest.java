package com.medineti.internalTool_v1.model.DTO.Template.field.request;

public record GridColumnTemplateRequest(
        String columnId ,
        String columnHeading ,
        boolean isStatic ,
        FieldTemplateRequest field
) {
}
