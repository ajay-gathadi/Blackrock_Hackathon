package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.ExpenseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingsService {

    public double calculateSavings(List<ExpenseDTO> expenses) {
        double totalSavings = 0;
        for (ExpenseDTO expense : expenses) {
            Double amount = expense.getAmount();
            if (amount != null) {
                double roundedAmount = Math.ceil(amount / 100.0) * 100.0;
                double savings = roundedAmount - amount;
                totalSavings += savings;
            }
        }
        return totalSavings;
    }
}
