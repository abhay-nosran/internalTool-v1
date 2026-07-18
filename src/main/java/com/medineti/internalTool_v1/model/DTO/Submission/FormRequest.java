package com.medineti.internalTool_v1.model.DTO.Submission;

import java.util.List;

public record FormRequest(

        Long templateId,

        List<FieldRequest> fields

) {
}
