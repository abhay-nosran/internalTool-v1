package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.TextFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.TextFieldTemplateResponse;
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


    public TextFieldTemplate(TextFieldTemplateRequest request){

        super(request);

        this.setPlaceholder(request.placeholder());
        this.setMaxLength(request.maxLength());

    }


    @Override
    public FieldTemplateResponse toResponse() {
        return new TextFieldTemplateResponse(this);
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
