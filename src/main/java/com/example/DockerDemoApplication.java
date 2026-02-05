package com.example.dockerdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DockerDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DockerDemoApplication.class, args);
    }

    @GetMapping("/hello")
    public String sayhello() {
        return "Hello, World from Docker Spring Boot!";
    }

    @GetMapping("/")
    public String home() {
        return "Spring Boot Docker Application is running!";
    }
}
