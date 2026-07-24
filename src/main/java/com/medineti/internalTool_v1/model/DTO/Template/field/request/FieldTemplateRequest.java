package com.medineti.internalTool_v1.model.DTO.Template.field.request;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;

import java.util.List;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextFieldTemplateRequest.class, name = "TEXT"),
        @JsonSubTypes.Type(value = IntegerFieldTemplateRequest.class, name = "INTEGER"),
        @JsonSubTypes.Type(value = DateFieldTemplateRequest.class, name = "DATE"),
        @JsonSubTypes.Type(value = RadioFieldTemplateRequest.class, name = "RADIO"),
        @JsonSubTypes.Type(value = CheckBoxFieldTemplateRequest.class, name = "CHECKBOX"),
        @JsonSubTypes.Type(value = SelectFieldTemplateRequest.class, name = "SELECT"),
        @JsonSubTypes.Type(value = FileUploadFieldTemplateRequest.class, name = "FILE_UPLOAD"),
        @JsonSubTypes.Type(value = TableFieldTemplateRequest.class, name = "TABLE"),
        @JsonSubTypes.Type(value = GridFieldTemplateRequest.class , name = "GRID")
})
public sealed interface FieldTemplateRequest permits  CheckBoxFieldTemplateRequest, DateFieldTemplateRequest, FileUploadFieldTemplateRequest, GridFieldTemplateRequest, IntegerFieldTemplateRequest, RadioFieldTemplateRequest, SelectFieldTemplateRequest, TableFieldTemplateRequest, TextFieldTemplateRequest {

    String fieldId();
    String label();
    String description();
    FieldType type();
    boolean required();
    List<FieldConditionRequest> conditions();

}
