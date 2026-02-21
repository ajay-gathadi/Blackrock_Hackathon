package com.blackrock.challenge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record SavingsByDateDTO(
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime start,
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime end,
    double amount,
    double profits,
    double taxBenefit
) {
    public static SavingsByDateDTOBuilder builder() {
        return new SavingsByDateDTOBuilder();
    }

    public static class SavingsByDateDTOBuilder {
        private LocalDateTime start;
        private LocalDateTime end;
        private double amount;
        private double profits;
        private double taxBenefit;

        public SavingsByDateDTOBuilder start(LocalDateTime start) { this.start = start; return this; }
        public SavingsByDateDTOBuilder end(LocalDateTime end) { this.end = end; return this; }
        public SavingsByDateDTOBuilder amount(double amount) { this.amount = amount; return this; }
        public SavingsByDateDTOBuilder profits(double profits) { this.profits = profits; return this; }
        public SavingsByDateDTOBuilder taxBenefit(double taxBenefit) { this.taxBenefit = taxBenefit; return this; }

        public SavingsByDateDTO build() {
            return new SavingsByDateDTO(start, end, amount, profits, taxBenefit);
        }
    }
}
