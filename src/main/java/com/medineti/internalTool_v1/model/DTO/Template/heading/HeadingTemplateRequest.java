package com.medineti.internalTool_v1.model.DTO.Template.heading;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.Template.Heading.HeadingType;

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
