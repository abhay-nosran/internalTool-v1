package com.medineti.internalTool_v1.model.DTO.Template;

import java.util.List;

public record FormTemplateResponse(
        Long id,
        String formId,
        String name,
        String description,
        Integer version,
        boolean active,
        List<HeadingTemplateResponse> headings
) {
}
