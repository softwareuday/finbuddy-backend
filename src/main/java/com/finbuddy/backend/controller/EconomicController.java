package com.finbuddy.backend.controller;

import com.finbuddy.backend.service.EconomicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/economic")
public class EconomicController {

    @Autowired
    private EconomicService economicService;

    @GetMapping("/indicators")
    public Map<String, Double> getIndicators() {
        return economicService.getLatestIndicators();
    }

    @PostMapping("/indicators")
    public ResponseEntity<?> updateIndicators(@RequestBody Map<String, Double> updates) {
        updates.forEach((key, value) -> economicService.updateIndicator(key, value));
        return ResponseEntity.ok().build();
    }
}