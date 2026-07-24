package com.medineti.internalTool_v1.model.DTO.FormRetrieval;

import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.FormStatus;

import java.util.List;

public record FormResponse(
        Long id,
        FormTemplateResponse template,
        FormStatus status,
        List<FieldResponse> fields
) {}
