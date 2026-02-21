package com.blackrock.challenge.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class InvalidTransactionDTO extends TransactionDTO {
    private String message;

    public InvalidTransactionDTO(TransactionDTO transaction, String message) {
        super(transaction.getTimestamp(), transaction.getAmount(), transaction.getCeiling(), transaction.getRemanent());
        this.message = message;
    }
}
