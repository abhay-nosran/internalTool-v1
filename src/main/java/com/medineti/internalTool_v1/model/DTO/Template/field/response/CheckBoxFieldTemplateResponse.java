package com.medineti.internalTool_v1.model.DTO.Template.field.response;



import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.CheckBoxFieldTemplate;
import com.medineti.internalTool_v1.model.Template.Field.FieldOption;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CheckBoxFieldTemplateResponse extends FieldTemplateResponse {

    private List<FieldOptionResponse> options;

    public CheckBoxFieldTemplateResponse(CheckBoxFieldTemplate checkBoxFieldTemplate) {

        super(checkBoxFieldTemplate) ;

        // fill its own attribute
        List<FieldOptionResponse> responses = new ArrayList<>() ;

        for(FieldOption option : checkBoxFieldTemplate.getOptions()){
            responses.add(new FieldOptionResponse(option.getId() , option.getLabel(),  option.getValue())) ;
        }

        this.setOptions(responses);

    }

    @Override
    public FieldType getType() {
        return FieldType.CHECKBOX;
    }
}
