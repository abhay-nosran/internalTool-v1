package com.medineti.internalTool_v1.model.DTO.Template;

import com.medineti.internalTool_v1.model.Template.HeadingType;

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