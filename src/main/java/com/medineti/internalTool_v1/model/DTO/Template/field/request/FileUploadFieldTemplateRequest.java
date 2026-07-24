package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;
public record FileUploadFieldTemplateRequest(

        String fieldId,
        String label,
        String description,
        boolean required,

        Boolean multiple,
        Integer maxFiles,
        Integer maxFileSizeMb,
        List<String> allowedExtensions,

        List<FieldConditionRequest> conditions

) implements FieldTemplateRequest {

    @Override
    public FieldType type() {
        return FieldType.FILE_UPLOAD;
    }
}
