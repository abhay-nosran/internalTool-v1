package com.medineti.internalTool_v1.service;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FormResponse;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Submission.FormRequest;
import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.Form;
import com.medineti.internalTool_v1.model.Template.Field.FieldTemplate;
import com.medineti.internalTool_v1.repo.FieldTemplateRepo;
import com.medineti.internalTool_v1.repo.FormRepo;
import com.medineti.internalTool_v1.repo.FormTemplateRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class FormService {

    @Autowired
    FormTemplateRepo formTemplateRepo ;

    @Autowired
    FieldTemplateRepo fieldTemplateRepo ;

    @Autowired
    FormTemplateService formTemplateService ;

    @Autowired
    FormRepo formRepo ;

    @Transactional
    public void createForm(FormRequest formRequest){

        // create a new form object and set template into it
        Form newForm = new Form() ;

        // load template
        // error handling needed here if templateId is null or invalid
        System.out.println(formRequest.templateId());
        newForm.setTemplate(formTemplateRepo.getReferenceById(formRequest.templateId()));

        // FormRequest have multiple FieldRequest in the fields
        // for each FieldRequest build Field and add to the fields list of newForm

        for(FieldRequest fieldRequest : formRequest.fields()){
            // get FildTemplate for the each fieldRequest
            FieldTemplate fieldTemplate = fieldTemplateRepo.getReferenceById(fieldRequest.fieldId()) ;
            Field newField = fieldTemplate.createField(fieldRequest) ;
            newField.setForm(newForm);
            newForm.getFields().add(newField) ;
        }

        newForm.setCreatedAt(LocalDateTime.now());
        newForm.setSubmittedAt(LocalDateTime.now());
        // save the newForm
        formRepo.save(newForm) ;
    }

    public FormResponse getForm(Long id){
        // error handling needed to be done

        // get the form using the given id
        Form form = formRepo.getReferenceById(id) ;

        // get the FormTemplateResponse
        FormTemplateResponse formTemplateResponse = formTemplateService.getFormTemplate(form.getTemplate().getId());

        // set the fields
        List<FieldResponse> responses = new ArrayList<>() ;

        for(Field field : form.getFields()){
            // get the field Repsonse for each field
            responses.add(field.getFieldResponse()) ;
        }

        return new FormResponse(form.getId() , formTemplateResponse , form.getStatus() , responses) ;
    }

    public List<FormResponse> getAllForms(){

        List<Long> ids = formRepo.findAllFormIds() ;
        List<FormResponse> responses = new ArrayList<>() ;

        for (Long id : ids){
            responses.add(this.getForm(id)) ;
        }

        return responses ;
    }

}
