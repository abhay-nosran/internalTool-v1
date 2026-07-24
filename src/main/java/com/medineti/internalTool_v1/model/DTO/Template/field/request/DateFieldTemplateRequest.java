package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.time.LocalDate;

import java.util.List;
public record DateFieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        boolean required,

        LocalDate minDate,
        LocalDate maxDate,

        List<FieldConditionRequest> conditions

) implements FieldTemplateRequest {

    @Override
    public FieldType type() {
        return FieldType.DATE;
    }
}
