package com.medineti.internalTool_v1.service;

import com.medineti.internalTool_v1.model.DTO.Template.*;
import com.medineti.internalTool_v1.model.Template.FieldTemplate;
import com.medineti.internalTool_v1.model.Template.FormTemplate;
import com.medineti.internalTool_v1.model.Template.HeadingTemplate;
import com.medineti.internalTool_v1.repo.FormTemplateRepo;
import com.medineti.internalTool_v1.repo.HeadingTemplateRepo;
import com.medineti.internalTool_v1.utils.FieldTemplateFactory;
import com.medineti.internalTool_v1.utils.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class FormTemplateService {

    @Autowired
    private FormTemplateRepo formTemplateRepo;
    @Autowired
    private HeadingTemplateRepo headingTemplateRepo;

    @Transactional
    public void createFormTemplate(FormTemplateRequest formTemplateRequest) {

        // Convert request to entity
        FormTemplate formTemplate = getFormTemplateObject(formTemplateRequest);

        // Find latest version
        int version = formTemplateRepo
                .findTopByFormIdOrderByVersionDesc(formTemplateRequest.formId())
                .map(existing -> existing.getVersion() + 1)
                .orElse(1);

        // Set version
        formTemplate.setVersion(version);

        // Save
        formTemplateRepo.save(formTemplate);
    }

    private FormTemplate getFormTemplateObject(FormTemplateRequest formTemplateRequest){
        // create a FormTemplate Object
        FormTemplate formTemplate = new FormTemplate() ;

        // add values
        formTemplate.setFormId(formTemplateRequest.formId());
        formTemplate.setName(formTemplateRequest.name());
        formTemplate.setDescription(formTemplateRequest.description());

        // initial values
        formTemplate.setActive(true);
        formTemplate.setVersion(1);


        int displayOrder = 0 ;
        // create headingTemplates
        for(HeadingTemplateRequest heading : formTemplateRequest.headings()){

            // create each heading
            this.createHeadingTemplate(heading , formTemplate , displayOrder++) ;

        }

        return formTemplate ;
    }

    public HeadingTemplate createHeadingTemplate(HeadingTemplateRequest headingTemplateRequest , FormTemplate formTemplate , int displayOrder){

        // create headingTemplate
        HeadingTemplate headingTemplate = new HeadingTemplate() ;

        // add this to formTemplate
        formTemplate.getHeadings().add(headingTemplate) ;

        // set initial values
        headingTemplate.setHeadingId(headingTemplateRequest.headingId());
        headingTemplate.setName(headingTemplateRequest.name());
        headingTemplate.setDescription(headingTemplateRequest.description());
        headingTemplate.setType(headingTemplateRequest.headingType());
        headingTemplate.setDisplayOrder(displayOrder);
        headingTemplate.setFormTemplate(formTemplate);

        displayOrder = 0 ;

        // set the headings
        for(HeadingTemplateRequest heading : headingTemplateRequest.headings()){

            HeadingTemplate newHeadingTemplate = this.createHeadingTemplate(heading , formTemplate , displayOrder++) ;
            newHeadingTemplate.setParent(headingTemplate);
            headingTemplate.getHeadings().add(newHeadingTemplate) ;
        }

        displayOrder = 0 ;
        // set the fields
        for(FieldTemplateRequest field : headingTemplateRequest.fields()){
            // create each fieldTemplate and add it to the heading
            FieldTemplate newFieldTemplate = this.createFieldTemplate(field , displayOrder++) ;
            newFieldTemplate.setHeading(headingTemplate);
            headingTemplate.getFields().add(newFieldTemplate) ;
        }
        // add it to list of headings
        return headingTemplate ;
    }

    public FieldTemplate createFieldTemplate(FieldTemplateRequest fieldTemplateRequest , int displayOrder){

        // check the type of FieldTemplate to be created
        FieldTemplate fieldTemplate = FieldTemplateFactory.generateFieldTemplate(fieldTemplateRequest);
        fieldTemplate.setDisplayOrder(displayOrder);

        return fieldTemplate ;
    }

    public FormTemplateResponse getFormTemplate(Long formId) throws ResourceNotFoundException {

        // get the form with the giveId
        FormTemplate formTemplate = formTemplateRepo.findById(formId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Form template not found with formId: " + formId
                        )
                );

        return this.getFormTemplateResponse(formTemplate) ;

    }

    public List<FormTemplateResponse> getFormTemplates(){

        // get all the formTemplate
        List<FormTemplate> formTemplates = formTemplateRepo.findAllTemplates() ;

        List<FormTemplateResponse> formTemplateResponses = new ArrayList<>( );

        for(FormTemplate formTemplate : formTemplates){

            formTemplateResponses.add(this.getFormTemplateResponse(formTemplate)) ;
        }

        return formTemplateResponses ;
    }

    FormTemplateResponse getFormTemplateResponse(FormTemplate formTemplate){
        // get the headings with the given of the formId
        List<HeadingTemplate> headings = headingTemplateRepo.findRootHeadingsByFormId(formTemplate.getFormId()) ;

        // iterate and get HeadingTemplateResponse for each heading
        List<HeadingTemplateResponse> headingResponses = new ArrayList<>();
        for(HeadingTemplate heading : headings){
            headingResponses.add(heading.getHeadingTemplateResponse()) ;
        }

        return new FormTemplateResponse(
                formTemplate.getId(),
                formTemplate.getFormId(),
                formTemplate.getName() ,
                formTemplate.getDescription() ,
                formTemplate.getVersion() ,
                formTemplate.isActive() ,
                headingResponses
        );
    }

    public void deleteFormTemplate(Long id) throws IllegalArgumentException{

        // delete formTemplate of the given id
        formTemplateRepo.deleteById(id);

    }

}
