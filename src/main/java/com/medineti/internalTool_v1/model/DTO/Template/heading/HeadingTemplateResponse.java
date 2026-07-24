package com.medineti.internalTool_v1.model.DTO.Template.heading;

import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.Template.Heading.HeadingType;

import java.util.List;

public record HeadingTemplateResponse(
        Long id,
        String headingId,
        String name,
        String description,
        HeadingType type,
        Integer displayOrder,
        List<HeadingTemplateResponse> headings,
        List<FieldTemplateResponse> fields
) {
}