package com.blackrock.challenge.controller;

import com.blackrock.challenge.dto.ExpenseDTO;
import com.blackrock.challenge.service.SavingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/savings")
public class SavingsController {

    @Autowired
    private SavingsService savingsService;

    @PostMapping("/calculate")
    public ResponseEntity<Double> calculateSavings(@RequestBody List<ExpenseDTO> expenses) {
        double savings = savingsService.calculateSavings(expenses);
        return ResponseEntity.ok(savings);
    }
}
