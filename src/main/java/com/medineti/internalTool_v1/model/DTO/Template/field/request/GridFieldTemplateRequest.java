package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;

public record GridFieldTemplateRequest(
        String fieldId,
        String label,
        String description,
        boolean required,
        List<FieldConditionRequest> conditions ,


        int numRows ,
        int numColumns ,

        List<GridColumnTemplateRequest> columns ,
        List<GridCellTemplateRequest> cells ,

        List<GridConditionRequest> gridConditions

) implements FieldTemplateRequest{
    @Override
    public FieldType type() {
        return FieldType.GRID;
    }
}
