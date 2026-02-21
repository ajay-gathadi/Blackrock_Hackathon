
package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.*;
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
        double amount = expense.amount();
        double roundedAmount = Math.ceil(amount / 100.0) * 100.0;
        double remanent = roundedAmount - amount;
        return TransactionDTO.builder()
                .timestamp(expense.timestamp())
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
            } else if (transaction.amount() > wage) {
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

        for (TransactionDTO transaction : request.transactions()) {
            double remanent = transaction.remanent();

            // Apply q periods
            List<PeriodDTO> matchingQPeriods = request.q().stream()
                    .filter(q -> !transaction.timestamp().isBefore(q.start()) && !transaction.timestamp().isAfter(q.end()))
                    .sorted(Comparator.comparing(PeriodDTO::start).reversed())
                    .collect(Collectors.toList());

            if (!matchingQPeriods.isEmpty()) {
                remanent = matchingQPeriods.get(0).fixed();
            }

            // Apply p periods - accumulate extras
            for (PeriodDTO p : request.p()) {
                if (!transaction.timestamp().isBefore(p.start()) && !transaction.timestamp().isAfter(p.end())) {
                    remanent += p.extra();
                }
            }

            // Create new transaction with updated remanent
            TransactionDTO updatedTransaction = new TransactionDTO(
                    transaction.timestamp(),
                    transaction.amount(),
                    transaction.ceiling(),
                    remanent
            );

            // Apply k periods
            boolean inAnyKPeriod = request.k().stream()
                    .anyMatch(k -> !transaction.timestamp().isBefore(k.start()) && !transaction.timestamp().isAfter(k.end()));

            if (inAnyKPeriod) {
                valid.add(updatedTransaction);
            } else {
                invalid.add(new InvalidTransactionDTO(updatedTransaction, "Not in any k period"));
            }
        }

        return FilterResponseDTO.builder()
                .valid(valid)
                .invalid(invalid)
                .build();
    }
}
