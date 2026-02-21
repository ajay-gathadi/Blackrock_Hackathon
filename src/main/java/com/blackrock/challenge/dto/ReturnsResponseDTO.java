package com.blackrock.challenge.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ReturnsResponseDTO {
    private double transactionsTotalAmount;
    private double transactionsTotalCeiling;
    private List<SavingsByDateDTO> savingsByDates;
}
