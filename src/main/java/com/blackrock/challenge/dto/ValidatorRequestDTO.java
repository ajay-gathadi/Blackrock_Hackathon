package com.blackrock.challenge.dto;

import lombok.Data;

import java.util.List;

@Data
public class ValidatorRequestDTO {
    private Double wage;
    private List<TransactionDTO> transactions;
}
