package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.*;
import com.hackathon.savingsbackend.dto.*;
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

        FilterRequestDTO filterRequest = new FilterRequestDTO();
        filterRequest.setQ(request.getQ());
        filterRequest.setP(request.getP());
        filterRequest.setK(request.getK());
        filterRequest.setTransactions(request.getTransactions());
        FilterResponseDTO filteredTransactions = transactionService.filterTransactions(filterRequest);


        double totalAmount = filteredTransactions.getValid().stream().mapToDouble(TransactionDTO::getAmount).sum();
        double totalCeiling = filteredTransactions.getValid().stream().mapToDouble(TransactionDTO::getCeiling).sum();

        List<SavingsByDateDTO> savingsByDates = request.getK().stream().map(k -> {
            List<TransactionDTO> transactionsInK = filteredTransactions.getValid().stream()
                    .filter(t -> !t.getTimestamp().isBefore(k.getStart()) && !t.getTimestamp().isAfter(k.getEnd()))
                    .collect(Collectors.toList());

            double amountInK = transactionsInK.stream().mapToDouble(TransactionDTO::getRemanent).sum();
            int years = 60 - request.getAge();
            if (years <= 0) {
                years = 5;
            }

            double finalAmount = amountInK * Math.pow(1 + 0.0711, years);
            double realValue = finalAmount / Math.pow(1 + request.getInflation() / 100, years);
            double profits = realValue - amountInK;

            double npsDeduction = Math.min(amountInK, Math.min(0.1 * request.getWage(), 200000));
            double taxBenefit = calculateTax(request.getWage()) - calculateTax(request.getWage() - npsDeduction);

            return SavingsByDateDTO.builder()
                    .start(k.getStart())
                    .end(k.getEnd())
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
        FilterRequestDTO filterRequest = new FilterRequestDTO();
        filterRequest.setQ(request.getQ());
        filterRequest.setP(request.getP());
        filterRequest.setK(request.getK());
        filterRequest.setTransactions(request.getTransactions());
        FilterResponseDTO filteredTransactions = transactionService.filterTransactions(filterRequest);

        double totalAmount = filteredTransactions.getValid().stream().mapToDouble(TransactionDTO::getAmount).sum();
        double totalCeiling = filteredTransactions.getValid().stream().mapToDouble(TransactionDTO::getCeiling).sum();

        List<SavingsByDateDTO> savingsByDates = request.getK().stream().map(k -> {
            List<TransactionDTO> transactionsInK = filteredTransactions.getValid().stream()
                    .filter(t -> !t.getTimestamp().isBefore(k.getStart()) && !t.getTimestamp().isAfter(k.getEnd()))
                    .collect(Collectors.toList());

            double amountInK = transactionsInK.stream().mapToDouble(TransactionDTO::getRemanent).sum();
            int years = 60 - request.getAge();
            if (years <= 0) {
                years = 5;
            }

            double finalAmount = amountInK * Math.pow(1 + 0.1449, years);
            double realValue = finalAmount / Math.pow(1 + request.getInflation() / 100, years);
            double profits = realValue - amountInK;

            return SavingsByDateDTO.builder()
                    .start(k.getStart())
                    .end(k.getEnd())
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
