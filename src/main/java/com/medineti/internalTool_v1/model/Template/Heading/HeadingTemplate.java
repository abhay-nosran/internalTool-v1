package com.medineti.internalTool_v1.model.Template.Heading;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.Template.Field.*;
import com.medineti.internalTool_v1.model.Template.Form.FormTemplate;
import com.medineti.internalTool_v1.utils.FieldTemplateFactory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HeadingTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // default value is null
    // can be set by user in order to do the query lateron
    private String headingId;

    private String name;

    // its mostly null/empty and can be removed in later versions
    private String description;

    @Enumerated(EnumType.STRING)
    private HeadingType type; // {Tab , Normal}

    // to be set by parent
    private Integer displayOrder;

    // to be set by parent  but even headings inside heading have this so there is problem setting that this way
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_template_id")
    private FormTemplate formTemplate;

    // to be set by parent
    // null if parent is FormTemplate
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_heading_id")
    private HeadingTemplate parent;

    @OneToMany(
            mappedBy = "parent",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<HeadingTemplate> headings = new ArrayList<>();

    @OneToMany(
            mappedBy = "heading",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<FieldTemplate> fields = new ArrayList<>();

    public HeadingTemplateResponse toResponse(){

        // get heading responses and field Responses

        // headings
        List<HeadingTemplateResponse> headings = new ArrayList<>() ;
        for(HeadingTemplate heading : this.headings){
            headings.add(heading.toResponse());
        }

        // fields
        List<FieldTemplateResponse> fields = new ArrayList<>();
        for(FieldTemplate field : this.fields){
            fields.add(field.toResponse()) ;
        }

        // create a HeadingTemplateResponse
        return new HeadingTemplateResponse(
                this.id ,
                this.headingId ,
                this.name ,
                this.description ,
                this.type ,
                this.displayOrder ,
                headings ,
                fields
        );
    }

    public HeadingTemplate(HeadingTemplateRequest headingTemplateRequest , FormTemplate formTemplate) {

        // add this to formTemplate
        formTemplate.getHeadings().add(this) ;

        // set initial values
        this.setHeadingId(headingTemplateRequest.headingId());
        this.setName(headingTemplateRequest.name());
        this.setDescription(headingTemplateRequest.description());
        this.setType(headingTemplateRequest.headingType());
        this.setDisplayOrder(displayOrder);
        this.setFormTemplate(formTemplate);

        List<HeadingTemplate> newHeadings = new ArrayList<>();
        displayOrder = 0 ;
        // set the headings
        for(HeadingTemplateRequest heading : headingTemplateRequest.headings()){

            HeadingTemplate newHeadingTemplate = new HeadingTemplate(heading , formTemplate) ;
            newHeadingTemplate.setDisplayOrder(displayOrder++);
            newHeadingTemplate.setParent(this);
            newHeadings.add(newHeadingTemplate) ;
        }

        this.setHeadings(newHeadings);

        List<FieldTemplate> newFields = new ArrayList<>() ;
        displayOrder = 0 ;
        // set the fields

        for(FieldTemplateRequest field : headingTemplateRequest.fields()){
            // create each fieldTemplate and add it to the heading
            FieldTemplate newFieldTemplate = FieldTemplateFactory.generateFieldTemplate(field) ;
            newFieldTemplate.setDisplayOrder(displayOrder++);
            newFieldTemplate.setHeading(this);
            newFields.add(newFieldTemplate) ;
        }

        this.setFields(newFields);
    }

}
