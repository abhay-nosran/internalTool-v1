package com.medineti.internalTool_v1.model.DTO.Template;

import java.time.LocalDate;
import java.util.List;

public record FieldTemplateResponse(

        Long id,

        String fieldId,
        String label,
        String description,
        FieldType type,
        boolean required,
        Integer displayOrder,

        String placeholder,
        Integer maxLength,

        Integer min,
        Integer max,

        LocalDate minDate,
        LocalDate maxDate,

        List<FieldOptionResponse> options,

        Boolean multiple,
        Integer maxFiles,
        Integer maxFileSizeMb,
        List<String> allowedExtensions ,

        List<FieldConditionResponse> conditions
) {
}
