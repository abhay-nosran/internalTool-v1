package com.medineti.internalTool_v1.model.DTO.Template;

import java.time.LocalDate;
import java.util.List;

public record FieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        FieldType type,
        boolean required,

        // Text
        String placeholder,
        Integer maxLength,

        // Number
        Integer min,
        Integer max,

        // Date
        LocalDate minDate,
        LocalDate maxDate,

        // Options
        List<FieldOptionRequest> options,

        // File Upload
        Boolean multiple,
        Integer maxFiles,
        Integer maxFileSizeMb,
        List<String> allowedExtensions,

        // conditions
        List<FieldConditionRequest> conditions

) {
}