package com.medineti.internalTool_v1.controller;

import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.form.FormTemplateResponse;
import com.medineti.internalTool_v1.service.FormTemplateService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(path = "/api")
public class FormTemplateController {

    @Autowired
    private FormTemplateService formTemplateService ;

    @PostMapping(path = "/template")
    public ResponseEntity<String> createFormTemplate(@RequestBody FormTemplateRequest formTemplateRequest){

        Long id = formTemplateService.createFormTemplate(formTemplateRequest) ;

        return new ResponseEntity<>("Form created SuccessFully with ID : " + id , HttpStatus.CREATED) ;

    }

    @GetMapping(path = "/template/{id}")
    public ResponseEntity<?> getFormTemplate(@PathVariable Long id){
        System.out.println("hit the view path");
        FormTemplateResponse formTemplateResponse = null ;

        try{

            formTemplateResponse = formTemplateService.getFormTemplate(id) ;
            return new ResponseEntity<>(formTemplateResponse , HttpStatus.OK) ;

        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND) ;
        }


    }

    @GetMapping(path = "/templates")
    public ResponseEntity<List<FormTemplateResponse>> getFormTemplates(){
        List<FormTemplateResponse> responses = formTemplateService.getFormTemplates() ;
        return new ResponseEntity<>(responses , HttpStatus.OK) ;
    }

    @DeleteMapping(path = "/template/{id}")
    public ResponseEntity<String> deleteFormTemplate(@PathVariable Long id){
        System.out.println("delete hit" + id);
        try {
            formTemplateService.deleteFormTemplate(id);
            return new ResponseEntity<>("Deleted successfully" , HttpStatus.OK) ;
        } catch (Exception e) {
            return new ResponseEntity<>("Not Deleted" , HttpStatus.BAD_REQUEST) ;
        }
    }

}
