package com.autoservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        System.out.println("GET /test called - SUCCESS!");
        return "Test API is working!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Auto Service!";
    }
}