package com.medineti.internalTool_v1.model.DTO.Template.field.request;

public record GridCellTemplateRequest(
        String parentColumnId ,
        int rowNum ,
        String value
) {
}
