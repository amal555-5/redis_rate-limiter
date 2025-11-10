package com.example.rate_limiter.controller;

import com.example.rate_limiter.service.RateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RateController {

    @Autowired
    private RateService rateService;

    @GetMapping("/test")
    public ResponseEntity<String> testApi(@RequestParam String userId) {
        boolean allowed = rateService.isAllowed(userId);

        if (!allowed) {
            return ResponseEntity.status(429).body("Too Many Requests – please wait!");
        }
        return ResponseEntity.ok("Request accepted for user " + userId);
    }
}
