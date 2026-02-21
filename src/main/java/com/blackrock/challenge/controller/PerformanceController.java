package com.blackrock.challenge.controller;

import com.blackrock.challenge.dto.PerformanceDTO;
import com.blackrock.challenge.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blackrock/challenge/v1/performance")
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    @GetMapping
    public ResponseEntity<PerformanceDTO> getPerformanceMetrics() {
        PerformanceDTO performance = performanceService.getPerformanceMetrics();
        return ResponseEntity.ok(performance);
    }
}
