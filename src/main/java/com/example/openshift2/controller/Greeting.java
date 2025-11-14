package com.example.openshift2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greeting {
    @GetMapping("/mengseu")
    public String greeting() {
        return "Hello Piseth kdab and Mengseu!";
    }
}
