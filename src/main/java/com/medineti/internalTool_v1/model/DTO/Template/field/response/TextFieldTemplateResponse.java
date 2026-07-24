package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.TextFieldTemplate;
import lombok.Data;

@Data
public class TextFieldTemplateResponse extends FieldTemplateResponse{

    private String placeholder;

    private Integer maxLength;

    public TextFieldTemplateResponse(TextFieldTemplate textFieldTemplate){
        super(textFieldTemplate);

        this.setPlaceholder(textFieldTemplate.getPlaceholder());
        this.setMaxLength(textFieldTemplate.getMaxLength());
    }

    @Override
    public FieldType getType() {
        return FieldType.TEXT;
    }
}
