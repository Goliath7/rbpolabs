package com.autoservice.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping
    public List<String> getAllCustomers() {
        System.out.println("GET /api/customers called - IT WORKS!");
        return Arrays.asList("Customer 1", "Customer 2", "Customer 3");
    }

    @GetMapping("/{id}")
    public String getCustomerById(@PathVariable Long id) {
        System.out.println("GET /api/customers/" + id + " called");
        return "Customer with id: " + id;
    }

    @PostMapping
    public String createCustomer(@RequestBody String customerData) {
        System.out.println("POST /api/customers called with data: " + customerData);
        return "Customer created: " + customerData;
    }
}