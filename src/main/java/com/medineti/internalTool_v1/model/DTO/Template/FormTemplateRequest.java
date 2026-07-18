package com.medineti.internalTool_v1.model.DTO.Template;

import java.util.List;

public record FormTemplateRequest(
        String formId ,
        String name ,
        String description,
        List<HeadingTemplateRequest> headings
) {
}
