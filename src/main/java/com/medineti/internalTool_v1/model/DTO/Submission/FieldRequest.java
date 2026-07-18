package com.medineti.internalTool_v1.model.DTO.Submission;

import tools.jackson.databind.JsonNode;

public record FieldRequest(

        Long fieldId,

        JsonNode value

) {
}
