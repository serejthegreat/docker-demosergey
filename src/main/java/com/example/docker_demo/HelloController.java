package com.example.docker_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello! Spring Boot application is running in Docker!";
    }

    @GetMapping("/info")
    public String info() {
        return "Docker laboratory work. Java 27.";
    }
}
