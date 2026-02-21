package com.blackrock.challenge.dto;

import java.util.List;

public record FilterRequestDTO(
    List<PeriodDTO> q,
    List<PeriodDTO> p,
    List<PeriodDTO> k,
    List<TransactionDTO> transactions
) {}
