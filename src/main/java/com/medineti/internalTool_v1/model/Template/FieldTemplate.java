package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.*;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class FieldTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String fieldId;

    private String label;

    private String description;

    private boolean required;

    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_heading_id")
    private HeadingTemplate heading;

    @OneToMany(
            mappedBy = "sourceField",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<FieldCondition> conditions = new ArrayList<>();

    public void setBasicValues(FieldTemplateRequest fieldTemplateRequest){
        this.setFieldId(fieldTemplateRequest.fieldId());
        this.setLabel(fieldTemplateRequest.label());
        this.setDescription(fieldTemplateRequest.description());
        this.setRequired(fieldTemplateRequest.required());

        // for each FieldConditionRequest generate a FieldContion
        for (FieldConditionRequest request : fieldTemplateRequest.conditions()){
            FieldCondition fieldCondition = new FieldCondition() ;
            fieldCondition.setValues(request);
            fieldCondition.setSourceField(this);
            this.conditions.add(fieldCondition) ;
        }
    }

    abstract public void setValues(FieldTemplateRequest fieldTemplateRequest);

    protected FieldTemplateResponse createResponse(
            FieldType type,
            String placeholder,
            Integer maxLength,
            Integer min,
            Integer max,
            LocalDate minDate,
            LocalDate maxDate,
            List<FieldOptionResponse> options,
            Boolean multiple,
            Integer maxFiles,
            Integer maxFileSizeMb,
            List<String> allowedExtensions ,
            List<FieldCondition> conditions
    ) {

        // get response from each FieldCondition in conditions
        List<FieldConditionResponse> fieldConditionResponses = new ArrayList<>() ;
        for(FieldCondition fieldCondition : conditions ){
            fieldConditionResponses.add((fieldCondition.getFieldConditionResponse())) ;
        }

        return new FieldTemplateResponse(
                id,
                fieldId,
                label,
                description,
                type,
                required,
                displayOrder,
                placeholder,
                maxLength,
                min,
                max,
                minDate,
                maxDate,
                options,
                multiple,
                maxFiles,
                maxFileSizeMb,
                allowedExtensions ,
                fieldConditionResponses
        );
    }

    abstract public FieldTemplateResponse getFieldTemplateResponse() ;

    public abstract Field createField(FieldRequest request)
            throws InvalidFieldDataException;
}
