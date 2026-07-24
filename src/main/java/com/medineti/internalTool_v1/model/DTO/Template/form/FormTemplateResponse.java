package com.medineti.internalTool_v1.model.DTO.Template.form;

import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateResponse;

import java.util.List;

public record FormTemplateResponse(
        Long id,
        String formId,
        String name,
        String description,
        Integer version,
        List<HeadingTemplateResponse> headings
) {
}
