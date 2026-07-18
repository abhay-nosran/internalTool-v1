package com.medineti.internalTool_v1.model.DTO.Template;

import com.medineti.internalTool_v1.model.Template.HeadingType;

import java.util.List;

public record HeadingTemplateRequest(
        String headingId ,
        String name ,
        String description ,
        HeadingType headingType ,
        List<HeadingTemplateRequest> headings ,
        List<FieldTemplateRequest> fields
) {
}
