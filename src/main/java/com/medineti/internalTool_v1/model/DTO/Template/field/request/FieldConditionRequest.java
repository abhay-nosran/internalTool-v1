package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.Template.Field.ConditionOperator;

public record FieldConditionRequest(

        ConditionOperator operator,

        String expectedValue,

        FieldTemplateRequest targetField

) {}
