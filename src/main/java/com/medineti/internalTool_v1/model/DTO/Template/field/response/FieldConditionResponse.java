package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.Template.Field.ConditionOperator;

public record FieldConditionResponse(

        Long id,

        ConditionOperator operator,

        String expectedValue,

        FieldTemplateResponse targetField

) {
}
