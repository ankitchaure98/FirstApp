package com.SpringBootCompany.FirstApp;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class Controller {

    @GetMapping   // ✅ THIS IS REQUIRED
    public String hello() {
        return "Welcome to Spring Boot Company!";
    }
}