package com.autoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AutoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AutoServiceApplication.class, args);
        System.out.println("=== Auto Service Application Started ===");
        System.out.println("=== Test URLs: ===");
        System.out.println("=== GET http://localhost:8080/test ===");
        System.out.println("=== GET http://localhost:8080/hello ===");
        System.out.println("=== GET http://localhost:8080/api/customers ===");
    }
}