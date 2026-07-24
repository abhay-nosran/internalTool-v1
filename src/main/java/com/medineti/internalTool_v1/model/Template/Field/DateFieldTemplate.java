package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.DateFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.DateFieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
//import com.medineti.internalTool_v1.model.DTO.Template.field.request.DateFieldTemplateRequest;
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

    public DateFieldTemplate(DateFieldTemplateRequest request){
        super(request);
        this.setMinDate(request.minDate());
        this.setMaxDate(request.maxDate());

    }

    public FieldTemplateResponse toResponse(){
        return new DateFieldTemplateResponse(this) ;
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
