package com.bhavish.SpringEcom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello ")
    public String great(){
        return "Wellcome to E-Commerce Application";
    }
}
