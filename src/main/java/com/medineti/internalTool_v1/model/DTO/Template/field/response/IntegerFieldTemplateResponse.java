package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.IntegerFieldTemplate;
import lombok.Data;

@Data
public class IntegerFieldTemplateResponse extends FieldTemplateResponse{
    private Integer min;

    private Integer max;

    @Override
    public FieldType getType() {
        return FieldType.INTEGER;
    }

    public IntegerFieldTemplateResponse(IntegerFieldTemplate integerFieldTemplate){

        super(integerFieldTemplate);
        this.setMax(integerFieldTemplate.getMax());
        this.setMin(integerFieldTemplate.getMin());
    }
}
