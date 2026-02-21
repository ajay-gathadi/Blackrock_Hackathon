package com.blackrock.challenge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record InvalidTransactionDTO(
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime timestamp,
    Double amount,
    Double ceiling,
    Double remanent,
    String message
) {
    public InvalidTransactionDTO(TransactionDTO transaction, String message) {
        this(transaction.timestamp(), transaction.amount(), transaction.ceiling(), transaction.remanent(), message);
    }
}
