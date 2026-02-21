package com.blackrock.challenge.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ValidatorResponseDTO {
    private List<TransactionDTO> valid;
    private List<InvalidTransactionDTO> invalid;
}
