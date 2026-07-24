package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;

public record CheckBoxFieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        boolean required,

        List<FieldOptionRequest> options,

        List<FieldConditionRequest> conditions

) implements FieldTemplateRequest {

    @Override
    public FieldType type() {
        return FieldType.CHECKBOX;
    }
}
