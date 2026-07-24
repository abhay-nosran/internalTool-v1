package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.CheckBoxFieldTemplate;
import com.medineti.internalTool_v1.model.Template.Field.FieldOption;
import com.medineti.internalTool_v1.model.Template.Field.SelectFieldTemplate;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SelectFieldTemplateResponse extends FieldTemplateResponse {

    private List<FieldOptionResponse> options;

    public SelectFieldTemplateResponse(SelectFieldTemplate selectFieldTemplate) {
        super(selectFieldTemplate) ;

        // fill its own attribute
        List<FieldOptionResponse> responses = new ArrayList<>() ;

        for(FieldOption option : selectFieldTemplate.getOptions()){
            responses.add(new FieldOptionResponse(option.getId() , option.getLabel(),  option.getValue())) ;
        }

        this.setOptions(responses);
    }

    @Override
    public FieldType getType() {
        return FieldType.SELECT;
    }
}
