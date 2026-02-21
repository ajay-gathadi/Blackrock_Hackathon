
package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReturnsService {

    private final TransactionService transactionService;

    public ReturnsService(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public ReturnsResponseDTO calculateNpsReturns(ReturnsRequestDTO request) {

        FilterRequestDTO filterRequest = new FilterRequestDTO(request.q(), request.p(), request.k(), request.transactions());
        FilterResponseDTO filteredTransactions = transactionService.filterTransactions(filterRequest);


        double totalAmount = filteredTransactions.valid().stream().mapToDouble(TransactionDTO::amount).sum();
        double totalCeiling = filteredTransactions.valid().stream().mapToDouble(TransactionDTO::ceiling).sum();

        List<SavingsByDateDTO> savingsByDates = request.k().stream().map(k -> {
            List<TransactionDTO> transactionsInK = filteredTransactions.valid().stream()
                    .filter(t -> !t.timestamp().isBefore(k.start()) && !t.timestamp().isAfter(k.end()))
                    .toList();

            double amountInK = transactionsInK.stream().mapToDouble(TransactionDTO::remanent).sum();
            int years = 60 - request.age();
            if (years <= 0) {
                years = 5;
            }

            double finalAmount = amountInK * Math.pow(1 + 0.0711, years);
            double realValue = finalAmount / Math.pow(1 + request.inflation() / 100, years);
            double profits = realValue - amountInK;

            double npsDeduction = Math.min(amountInK, Math.min(0.1 * request.wage(), 200000));
            double taxBenefit = calculateTax(request.wage()) - calculateTax(request.wage() - npsDeduction);

            return SavingsByDateDTO.builder()
                    .start(k.start())
                    .end(k.end())
                    .amount(amountInK)
                    .profits(profits)
                    .taxBenefit(taxBenefit)
                    .build();
        }).collect(Collectors.toList());

        return ReturnsResponseDTO.builder()
                .transactionsTotalAmount(totalAmount)
                .transactionsTotalCeiling(totalCeiling)
                .savingsByDates(savingsByDates)
                .build();
    }


    public ReturnsResponseDTO calculateIndexReturns(ReturnsRequestDTO request) {
        FilterRequestDTO filterRequest = new FilterRequestDTO(request.q(), request.p(), request.k(), request.transactions());
        FilterResponseDTO filteredTransactions = transactionService.filterTransactions(filterRequest);

        double totalAmount = filteredTransactions.valid().stream().mapToDouble(TransactionDTO::amount).sum();
        double totalCeiling = filteredTransactions.valid().stream().mapToDouble(TransactionDTO::ceiling).sum();

        List<SavingsByDateDTO> savingsByDates = request.k().stream().map(k -> {
            List<TransactionDTO> transactionsInK = filteredTransactions.valid().stream()
                    .filter(t -> !t.timestamp().isBefore(k.start()) && !t.timestamp().isAfter(k.end()))
                    .collect(Collectors.toList());

            double amountInK = transactionsInK.stream().mapToDouble(TransactionDTO::remanent).sum();
            int years = 60 - request.age();
            if (years <= 0) {
                years = 5;
            }

            double finalAmount = amountInK * Math.pow(1 + 0.1449, years);
            double realValue = finalAmount / Math.pow(1 + request.inflation() / 100, years);
            double profits = realValue - amountInK;

            return SavingsByDateDTO.builder()
                    .start(k.start())
                    .end(k.end())
                    .amount(amountInK)
                    .profits(profits)
                    .taxBenefit(0)
                    .build();
        }).collect(Collectors.toList());

        return ReturnsResponseDTO.builder()
                .transactionsTotalAmount(totalAmount)
                .transactionsTotalCeiling(totalCeiling)
                .savingsByDates(savingsByDates)
                .build();
    }

    private double calculateTax(double income) {
        if (income <= 700000) {
            return 0;
        } else if (income <= 1000000) {
            return (income - 700000) * 0.1;
        } else if (income <= 1200000) {
            return 30000 + (income - 1000000) * 0.15;
        } else if (income <= 1500000) {
            return 30000 + 30000 + (income - 1200000) * 0.2;
        } else {
            return 30000 + 30000 + 60000 + (income - 1500000) * 0.3;
        }
    }
}
