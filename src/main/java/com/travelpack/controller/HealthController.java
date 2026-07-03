package com.travelpack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "🧳 TravelPack is running!");
        response.put("timestamp", LocalDateTime.now().toString());
        return response;
    }

    // ✅ ADD THIS NEW ENDPOINT
    @GetMapping("/simple-test")
    public String simpleTest() {
        return "Hello! This is a simple test endpoint.";
    }
}