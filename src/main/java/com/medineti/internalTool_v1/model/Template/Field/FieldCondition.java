package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldConditionRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldConditionResponse;
import com.medineti.internalTool_v1.utils.FieldTemplateFactory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FieldCondition {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_field_id")
    private FieldTemplate sourceField;

    @Enumerated(EnumType.STRING)
    private ConditionOperator operator;

    private String expectedValue;

    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JoinColumn(name = "target_field_id")
    private FieldTemplate targetField;

//    ConditionOperator operator,
//
//    String expectedValue,
//
//    FieldTemplateRequest targetField
    public void setValues(FieldConditionRequest fieldConditionRequest){

        this.setOperator(fieldConditionRequest.operator());
        this.setExpectedValue(fieldConditionRequest.expectedValue());

        // create fieldTemplate from FieldTemplateRequest
        FieldTemplate newField = FieldTemplateFactory.generateFieldTemplate(fieldConditionRequest.targetField()) ;

        this.setTargetField(newField);
    }


//    Long id,
//
//    ConditionOperator operator,
//
//    String expectedValue,
//
//    FieldTemplateResponse targetField

    // to get response
    public FieldConditionResponse getFieldConditionResponse(){
        return new FieldConditionResponse(
                this.getId() ,
                this.getOperator() ,
                this.getExpectedValue() ,
                this.getTargetField().toResponse()
        );
    }
}
