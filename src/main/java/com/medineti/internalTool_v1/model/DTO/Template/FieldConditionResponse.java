package com.medineti.internalTool_v1.model.DTO.Template;

import com.medineti.internalTool_v1.model.Template.ConditionOperator;

public record FieldConditionResponse(

        Long id,

        ConditionOperator operator,

        String expectedValue,

        FieldTemplateResponse targetField

) {
}
