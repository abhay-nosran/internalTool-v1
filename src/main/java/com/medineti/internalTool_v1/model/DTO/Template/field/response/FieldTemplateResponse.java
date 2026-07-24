package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.CheckBoxFieldTemplate;
import com.medineti.internalTool_v1.model.Template.Field.FieldCondition;
import com.medineti.internalTool_v1.model.Template.Field.FieldTemplate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class FieldTemplateResponse {

    private Long id;
    private String fieldId;
    private String label;
    private String description;
    private boolean required;
    private Integer displayOrder;

    private List<FieldConditionResponse> conditions;

    protected FieldTemplateResponse(FieldTemplate fieldTemplate) {

        this.setId(fieldTemplate.getId());
        this.setFieldId(fieldTemplate.getFieldId());
        this.setLabel(fieldTemplate.getLabel());
        this.setDescription(fieldTemplate.getDescription());
        this.setRequired(fieldTemplate.isRequired());
        this.setDisplayOrder(fieldTemplate.getDisplayOrder());

        // get response for each condition and set it inside the conditions
        List<FieldConditionResponse> fieldConditionResponses = new ArrayList<>() ;

        for(FieldCondition fieldCondition : fieldTemplate.getConditions() ){
            fieldConditionResponses.add((fieldCondition.getFieldConditionResponse())) ;
        }

        this.setConditions(fieldConditionResponses);
    }

    public abstract FieldType getType();

}
