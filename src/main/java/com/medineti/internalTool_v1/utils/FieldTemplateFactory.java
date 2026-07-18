package com.medineti.internalTool_v1.utils;

import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.FieldType;
import com.medineti.internalTool_v1.model.Template.*;
import org.springframework.stereotype.Component;

@Component
public class FieldTemplateFactory {

    public static FieldTemplate generateFieldTemplate(FieldTemplateRequest fieldTemplateRequest){
        FieldType type = fieldTemplateRequest.type()  ;
        FieldTemplate fieldTemplate ;

        if(type == FieldType.DATE) {
            fieldTemplate = new DateFieldTemplate();
        }else if (type == FieldType.CHECKBOX){
            fieldTemplate = new CheckBoxFieldTemplate() ;
        }else if(type == FieldType.INTEGER){
            fieldTemplate = new IntegerFieldTemplate() ;
        }else if(type == FieldType.RADIO){
            fieldTemplate =  new RadioFieldTemplate() ;
        }else if(type == FieldType.SELECT){
            fieldTemplate = new SelectFieldTemplate() ;
        }else {
            fieldTemplate = new TextFieldTemplate() ;
        }

        fieldTemplate.setValues(fieldTemplateRequest);
        return fieldTemplate ;
    }

}
