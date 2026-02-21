
package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.*;
import com.hackathon.savingsbackend.dto.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    public List<TransactionDTO> parseTransactions(List<ExpenseDTO> expenses) {
        return expenses.stream()
                .map(this::parseTransaction)
                .collect(Collectors.toList());
    }

    private TransactionDTO parseTransaction(ExpenseDTO expense) {
        double amount = expense.getAmount();
        double roundedAmount = Math.ceil(amount / 100.0) * 100.0;
        double remanent = roundedAmount - amount;
        return TransactionDTO.builder()
                .timestamp(expense.getTimestamp())
                .amount(amount)
                .ceiling(roundedAmount)
                .remanent(remanent)
                .build();
    }

    public ValidatorResponseDTO validateTransactions(Double wage, List<TransactionDTO> transactions) {
        List<TransactionDTO> valid = new ArrayList<>();
        List<InvalidTransactionDTO> invalid = new ArrayList<>();
        Set<TransactionDTO> uniqueTransactions = new HashSet<>();

        for (TransactionDTO transaction : transactions) {
            if (!uniqueTransactions.add(transaction)) {
                invalid.add(new InvalidTransactionDTO(transaction, "Duplicate transaction"));
            } else if (transaction.getAmount() > wage) {
                invalid.add(new InvalidTransactionDTO(transaction, "Amount exceeds wage"));
            } else {
                valid.add(transaction);
            }
        }

        return ValidatorResponseDTO.builder()
                .valid(valid)
                .invalid(invalid)
                .build();
    }

    public FilterResponseDTO filterTransactions(FilterRequestDTO request) {
        List<TransactionDTO> valid = new ArrayList<>();
        List<InvalidTransactionDTO> invalid = new ArrayList<>();

        for (TransactionDTO transaction : request.getTransactions()) {
            double remanent = transaction.getRemanent();

            // Apply q periods
            List<PeriodDTO> matchingQPeriods = request.getQ().stream()
                    .filter(q -> !transaction.getTimestamp().isBefore(q.getStart()) && !transaction.getTimestamp().isAfter(q.getEnd()))
                    .sorted(Comparator.comparing(PeriodDTO::getStart).reversed())
                    .collect(Collectors.toList());

            if (!matchingQPeriods.isEmpty()) {
                remanent = matchingQPeriods.get(0).getFixed();
            }

            // Apply p periods
            request.getP().stream()
                    .filter(p -> !transaction.getTimestamp().isBefore(p.getStart()) && !transaction.getTimestamp().isAfter(p.getEnd()))
                    .forEach(p -> transaction.setRemanent(transaction.getRemanent() + p.getExtra()));

            transaction.setRemanent(remanent);

            // Apply k periods
            boolean inAnyKPeriod = request.getK().stream()
                    .anyMatch(k -> !transaction.getTimestamp().isBefore(k.getStart()) && !transaction.getTimestamp().isAfter(k.getEnd()));

            if (inAnyKPeriod) {
                valid.add(transaction);
            } else {
                invalid.add(new InvalidTransactionDTO(transaction, "Not in any k period"));
            }
        }

        return FilterResponseDTO.builder()
                .valid(valid)
                .invalid(invalid)
                .build();
    }
}

