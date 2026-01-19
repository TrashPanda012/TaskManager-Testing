package com.example.taskmanagerbackend.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/prueba")
    public String prueba() {
        return "Task Manager is up and running";
    }
}
