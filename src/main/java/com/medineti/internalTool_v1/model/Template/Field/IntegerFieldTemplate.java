package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.IntegerFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.IntegerFieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.IntegerField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IntegerFieldTemplate extends FieldTemplate{

    private Integer min;

    private Integer max;

    public IntegerFieldTemplate(IntegerFieldTemplateRequest request){

        super(request);
        this.setMax(request.max());
        this.setMin(request.min());
    }

    @Override
    public FieldTemplateResponse toResponse() {
        return new IntegerFieldTemplateResponse(this);
    }

    @Override
    public Field createField(FieldRequest request) {

        if (!request.value().isInt()) {
            throw new InvalidFieldDataException("Expected an integer.");
        }

        Integer value = request.value().asInt();

        if (getMin() != null && value < getMin()) {
            throw new InvalidFieldDataException(
                    getLabel() + " is below minimum value."
            );
        }

        if (getMax() != null && value > getMax()) {
            throw new InvalidFieldDataException(
                    getLabel() + " exceeds maximum value."
            );
        }

        IntegerField field = new IntegerField();

        field.setTemplate(this);
        field.setValue(value);

        return field;
    }
}