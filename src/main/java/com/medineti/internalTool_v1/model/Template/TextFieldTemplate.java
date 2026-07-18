package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.TextField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TextFieldTemplate extends FieldTemplate{

    private String placeholder;

    private Integer maxLength;

    @Override
    public void setValues(FieldTemplateRequest fieldTemplateRequest){
        setBasicValues(fieldTemplateRequest);

        this.setPlaceholder(fieldTemplateRequest.placeholder());
        this.setMaxLength(fieldTemplateRequest.maxLength());

    }

    @Transient
    public FieldTemplateResponse getFieldTemplateResponse() {

        return createResponse(
                FieldType.TEXT,
                placeholder,
                maxLength,
                null,
                null,
                null,
                null,
                List.of(),
                null,
                null,
                null,
                null,
                this.getConditions()
        );
    }

    @Override
    public Field createField(FieldRequest request) {

        if (!request.value().isTextual()) {
            throw new InvalidFieldDataException("Expected a text value.");
        }

        String value = request.value().asText();

        if (isRequired() && value.isBlank()) {
            throw new InvalidFieldDataException(getLabel() + " is required.");
        }

        if (getMaxLength() != null && value.length() > getMaxLength()) {
            throw new InvalidFieldDataException(
                    getLabel() + " exceeds maximum length."
            );
        }

        TextField field = new TextField();

        field.setTemplate(this);
        field.setValue(value);

        return field;
    }
}
