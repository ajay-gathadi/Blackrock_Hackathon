package com.blackrock.challenge.dto;

import java.util.List;

public record ReturnsResponseDTO(
    double transactionsTotalAmount,
    double transactionsTotalCeiling,
    List<SavingsByDateDTO> savingsByDates
) {
    public static ReturnsResponseDTOBuilder builder() {
        return new ReturnsResponseDTOBuilder();
    }

    public static class ReturnsResponseDTOBuilder {
        private double transactionsTotalAmount;
        private double transactionsTotalCeiling;
        private List<SavingsByDateDTO> savingsByDates;

        public ReturnsResponseDTOBuilder transactionsTotalAmount(double transactionsTotalAmount) { this.transactionsTotalAmount = transactionsTotalAmount; return this; }
        public ReturnsResponseDTOBuilder transactionsTotalCeiling(double transactionsTotalCeiling) { this.transactionsTotalCeiling = transactionsTotalCeiling; return this; }
        public ReturnsResponseDTOBuilder savingsByDates(List<SavingsByDateDTO> savingsByDates) { this.savingsByDates = savingsByDates; return this; }

        public ReturnsResponseDTO build() {
            return new ReturnsResponseDTO(transactionsTotalAmount, transactionsTotalCeiling, savingsByDates);
        }
    }
}
