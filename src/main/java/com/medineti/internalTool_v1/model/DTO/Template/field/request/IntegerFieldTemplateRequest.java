package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;

public record IntegerFieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        boolean required,

        Integer min,
        Integer max,

        List<FieldConditionRequest> conditions

) implements FieldTemplateRequest {

    @Override
    public FieldType type() {
        return FieldType.INTEGER;
    }
}
