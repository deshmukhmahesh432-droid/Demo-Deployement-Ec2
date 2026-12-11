package com.example.demo;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "STS Spring Boot Application is running successfully!";
    }

    @GetMapping("/api/status")
    public Map<String, Object> status() {
        return Map.of(
            "application", "sts-demo-app",
            "status", "UP",
            "timestamp", LocalDateTime.now().toString()
        );
    }
}
