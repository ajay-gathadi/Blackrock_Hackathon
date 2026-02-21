package com.blackrock.challenge.dto;

import lombok.Data;

import java.util.List;

@Data
public class FilterRequestDTO {
    private List<PeriodDTO> q;
    private List<PeriodDTO> p;
    private List<PeriodDTO> k;
    private List<TransactionDTO> transactions;
}
