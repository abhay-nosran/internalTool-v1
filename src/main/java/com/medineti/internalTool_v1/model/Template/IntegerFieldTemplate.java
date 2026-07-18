package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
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

    @Override
    public void setValues(FieldTemplateRequest fieldTemplateRequest){

        this.setBasicValues(fieldTemplateRequest);
        this.setMax(fieldTemplateRequest.max());
        this.setMin(fieldTemplateRequest.min());

    }
    @Override
    @Transient
    public FieldTemplateResponse getFieldTemplateResponse() {

        return createResponse(
                FieldType.INTEGER,
                null,
                null,
                min,
                max,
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