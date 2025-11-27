package RBPO1.rbpo1.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello! EEEEEE";
    }

    @GetMapping("/greet")
    public String greet(String name) {
        if (name == null) {
            return "Hello, Guest!";
        }
        return "Hello, " + name + "!";
    }
}