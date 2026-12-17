package com.slug.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello(int x, int y){
        
        return "Hello SUM IS :" + " " + (x + y) ;
    }   
}