package com.medineti.internalTool_v1.model.Template.Form;

import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateRequest;
import com.medineti.internalTool_v1.model.Template.Heading.HeadingTemplate;
import com.medineti.internalTool_v1.model.Template.Field.TemplateState;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

// Every version of a FormTemplate will start its journey form Draft State
// DRAFT State : FormTemplate can be deleted/edited
//              how ? -> Create a new FormTemplate with the same version and delete it

// ACTIVE State : FormTemplate is being used so it can be edited / deleted to maintain consistency
//                  -> Only new Version can be created
//                      how ? Copy and create the same FormTemplate with newerVersion

// CLOSED State : FormTemplate is closed of FormFilling , but can't be edited / deleted until their form data is migrated


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormTemplate {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    Long id ;

    @Column
    private String formId ;
    private String name ;
    private String description ; // Not needed

    // start with version 1
    // whenever the form template is updated its version is changed to newer one
    // versioning is done to make the already used to live forever to ensure backward compatibility
    private Integer version ;

    // Active means Template can be used to fill the form
//    private boolean active ;

    // instead of active field its better to use a more verbose field
    // with multiple states of a form like
    // 1 . DRAFT (Template is being created , not ready to be a form yet)
    // 2 . ACTIVE (Template is ready and being used as a form)
    // 3 . CLOSED (Template is closed for filling )

    // Note :
    // Template can only be edited in Draft State .
    private TemplateState state ;

    @OneToMany(
            mappedBy = "formTemplate",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<HeadingTemplate> headings = new ArrayList<>();

    private FormTemplateResponse getFormTemplateResponse(){

        // headings of this contain all headings but we are only interested in the headings whose parent is null
        // either we can travese the headings and get the nulls
        // get the nulls from the database and use them and wrap them into a formTemplateResponse
        return null ;

    }

    // function that will take the formTemplateRequest and create a new Form Template
    // input : FormTemplateRequest
    // output : FormTemplate
    // we could achieve this with the help of a constructor as well
    public FormTemplate(FormTemplateRequest formTemplateRequest){

        this.setFormId(formTemplateRequest.formId());
        this.setName(formTemplateRequest.name());
        this.setDescription(formTemplateRequest.description());

        // version of new Form Template is 1
        this.setVersion(1);

        // the status of the new FormTemplate will always be Draft
        this.setState(TemplateState.DRAFT);

        // Status of new Form Template is Always
        // headings present inside this formTemplateRequest needed to be created
        List<HeadingTemplate> newHeadings = new ArrayList<>() ;

        int displayOrder = 0 ;
        for(HeadingTemplateRequest headingRequest : formTemplateRequest.headings()){

            HeadingTemplate headingTemplate = new HeadingTemplate(headingRequest , this) ;
            headingTemplate.setDisplayOrder(displayOrder++);
            headingTemplate.setParent(null);
            newHeadings.add(headingTemplate) ;

        }

        // set the headings
        this.setHeadings(newHeadings);
    }

}
