package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldConditionRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldConditionResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldOptionResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Template.Heading.HeadingTemplate;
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

    // to be set by parent
    private Integer displayOrder;

    // to be set by parent
    // could be null
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_heading_id")
    private HeadingTemplate heading;

    @OneToMany(
            mappedBy = "sourceField",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<FieldCondition> conditions = new ArrayList<>();

    protected FieldTemplate(FieldTemplateRequest fieldTemplateRequest){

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

    abstract public FieldTemplateResponse toResponse() ;

    public abstract Field createField(FieldRequest request)
            throws InvalidFieldDataException;
}
