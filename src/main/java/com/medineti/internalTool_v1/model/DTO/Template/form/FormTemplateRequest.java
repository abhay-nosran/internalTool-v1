package com.medineti.internalTool_v1.model.DTO.Template.form;

import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateRequest;

import java.util.List;

public record FormTemplateRequest(
        String formId , // could be given by user or else it is null
        String name ,   //
        String description, // mostly null to be used later for AI purpose
        List<HeadingTemplateRequest> headings
) {
}
