package com.medineti.internalTool_v1.service;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.heading.HeadingTemplateResponse;
import com.medineti.internalTool_v1.model.Template.Field.FieldTemplate;
import com.medineti.internalTool_v1.model.Template.Form.FormTemplate;
import com.medineti.internalTool_v1.model.Template.Heading.HeadingTemplate;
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

    // To create the FormTemplate and written its Database id
    @Transactional
    public Long createFormTemplate(FormTemplateRequest formTemplateRequest) {

        // Convert request to entity
        FormTemplate formTemplate = new FormTemplate(formTemplateRequest) ;

        // Save
        return (formTemplateRepo.save(formTemplate)).getId();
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

    public FormTemplateResponse getFormTemplateResponse(FormTemplate formTemplate){
        // get the headings with the given of the formId
        List<HeadingTemplate> headings = headingTemplateRepo.findRootHeadingsById(formTemplate.getId()) ;

        // iterate and get HeadingTemplateResponse for each heading
        List<HeadingTemplateResponse> headingResponses = new ArrayList<>();
        for(HeadingTemplate heading : headings){
            headingResponses.add(heading.toResponse()) ;
        }

        return new FormTemplateResponse(
                formTemplate.getId(),
                formTemplate.getFormId(),
                formTemplate.getName() ,
                formTemplate.getDescription() ,
                formTemplate.getVersion() ,
                headingResponses
        );
    }

    public void deleteFormTemplate(Long id) throws IllegalArgumentException{

        // delete formTemplate of the given id
        formTemplateRepo.deleteById(id);

    }

}
