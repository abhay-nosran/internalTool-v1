package com.medineti.internalTool_v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping(path="/hello")
    public String sayHello(){

        return "Hello" ;
    }
}
