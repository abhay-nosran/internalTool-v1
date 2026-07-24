package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.DateFieldTemplate;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DateFieldTemplateResponse extends FieldTemplateResponse {

    private LocalDate minDate ;
    private LocalDate maxDate ;

    @Override
    public FieldType getType() {
        return FieldType.DATE;
    }

    public DateFieldTemplateResponse(DateFieldTemplate dateFieldTemplate){
        super(dateFieldTemplate);

        this.setMaxDate(dateFieldTemplate.getMaxDate());
        this.setMinDate(dateFieldTemplate.getMinDate());

    }
}
