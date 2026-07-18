package com.medineti.internalTool_v1.model.DTO.Template;

import com.medineti.internalTool_v1.model.Template.ConditionOperator;

public record FieldConditionRequest(

        ConditionOperator operator,

        String expectedValue,

        FieldTemplateRequest targetField

) {}
