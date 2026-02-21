package com.blackrock.challenge.dto;

import lombok.Data;

import java.util.List;

@Data
public class ReturnsRequestDTO {
    private int age;
    private double wage;
    private double inflation;
    private List<PeriodDTO> q;
    private List<PeriodDTO> p;
    private List<PeriodDTO> k;
    private List<TransactionDTO> transactions;
}
