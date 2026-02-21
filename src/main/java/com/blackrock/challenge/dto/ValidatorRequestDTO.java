package com.blackrock.challenge.dto;

import java.util.List;

public record ValidatorRequestDTO(
    Double wage,
    List<TransactionDTO> transactions
) {}
