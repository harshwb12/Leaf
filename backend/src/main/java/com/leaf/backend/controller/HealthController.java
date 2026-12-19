package com.leaf.backend.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;


@RestController 
public class HealthController {
    
    @GetMapping("/api/health")
    public Map<String,String> healthCheck() {
        return Map.of(
        "application", "Leaf",
            "status", "UP",
            "message", "Welcome to Leaf!");
    }
    
    
}
