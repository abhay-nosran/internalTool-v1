package com.medineti.internalTool_v1.controller;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FormResponse;
import com.medineti.internalTool_v1.model.DTO.Submission.FormRequest;
import com.medineti.internalTool_v1.model.Submission.Form;
import com.medineti.internalTool_v1.service.FormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@Controller
@RequestMapping("/api/Form")
public class FormController {

    @Autowired
    FormService formService ;

    @PostMapping("/create")
    public ResponseEntity<?> createForm(@RequestBody FormRequest formRequest){

        formService.createForm(formRequest) ;
        System.out.println(formRequest);
        return  new ResponseEntity<>("Form Created Successfully" , HttpStatus.CREATED) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormResponse> getForm(@PathVariable Long id){

        FormResponse formResponse = formService.getForm(id) ;
        return new ResponseEntity<>(formResponse ,HttpStatus.OK) ;
    }

    @GetMapping(path = "")
    public ResponseEntity<List<FormResponse>> getAllForm(){

        List<FormResponse> responses = formService.getAllForms() ;
        return new ResponseEntity<>(responses , HttpStatus.OK) ;
    }
}
