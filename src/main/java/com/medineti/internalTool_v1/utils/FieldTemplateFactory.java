package com.medineti.internalTool_v1.utils;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.*;
import com.medineti.internalTool_v1.model.Template.Field.*;
import org.springframework.stereotype.Component;

@Component
public class FieldTemplateFactory {

    public static FieldTemplate generateFieldTemplate(FieldTemplateRequest request){
        FieldType type = request.type()  ;
        FieldTemplate fieldTemplate ;

        if(type == FieldType.DATE) {
            fieldTemplate = new DateFieldTemplate((DateFieldTemplateRequest) request);
        }else if (type == FieldType.CHECKBOX){
            fieldTemplate = new CheckBoxFieldTemplate((CheckBoxFieldTemplateRequest) request) ;
        }else if(type == FieldType.INTEGER){
            fieldTemplate = new IntegerFieldTemplate((IntegerFieldTemplateRequest) request) ;
        }else if(type == FieldType.RADIO){
            fieldTemplate =  new RadioFieldTemplate((RadioFieldTemplateRequest) request) ;
        }else if(type == FieldType.SELECT){
            fieldTemplate = new SelectFieldTemplate((SelectFieldTemplateRequest) request) ;
        }else if(type == FieldType.TEXT){
            fieldTemplate = new TextFieldTemplate((TextFieldTemplateRequest) request) ;
        }else if (type == FieldType.FILE_UPLOAD){
            fieldTemplate = new FileUploadFieldTemplate((FileUploadFieldTemplateRequest) request) ;
        }else if (type == FieldType.TABLE){
            fieldTemplate = new TableFieldTemplate((TableFieldTemplateRequest) request) ;
        }else if(type == FieldType.GRID){
            fieldTemplate = new GridFieldTemplate((GridFieldTemplateRequest) request) ;
        }else{
            fieldTemplate = null ;
        }

        return fieldTemplate ;
    }

}
