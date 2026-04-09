package com.example.spring_jwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GeneralController {

    @GetMapping("/hello")
    public ResponseEntity<String> returnHello(){
        return ResponseEntity.ok("Hello World");
    }

}
