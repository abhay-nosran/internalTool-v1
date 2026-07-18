package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.Submission.DateField;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DateFieldTemplate extends FieldTemplate{

    private LocalDate minDate;

    private LocalDate maxDate;

    @Override
    public void setValues(FieldTemplateRequest fieldTemplateRequest){
        setBasicValues(fieldTemplateRequest);

        this.setMinDate(fieldTemplateRequest.minDate());
        this.setMaxDate(fieldTemplateRequest.maxDate());
    }

    @Override
    @Transient
    public FieldTemplateResponse getFieldTemplateResponse() {

        return createResponse(
                FieldType.DATE,
                null,
                null,
                null,
                null,
                minDate,
                maxDate,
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
            throw new InvalidFieldDataException("Expected a date.");
        }

        LocalDate value;

        try {
            value = LocalDate.parse(request.value().asText());
        }
        catch (Exception ex) {
            throw new InvalidFieldDataException("Invalid date format.");
        }

        if (getMinDate() != null && value.isBefore(getMinDate())) {
            throw new InvalidFieldDataException(
                    getLabel() + " is before minimum date."
            );
        }

        if (getMaxDate() != null && value.isAfter(getMaxDate())) {
            throw new InvalidFieldDataException(
                    getLabel() + " is after maximum date."
            );
        }

        DateField field = new DateField();

        field.setTemplate(this);
        field.setValue(value);

        return field;
    }
}
