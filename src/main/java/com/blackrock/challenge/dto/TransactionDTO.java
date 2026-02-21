package com.blackrock.challenge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record TransactionDTO(
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime timestamp,
    Double amount,
    Double ceiling,
    Double remanent
) {
    // Builder-like static factory method
    public static TransactionDTOBuilder builder() {
        return new TransactionDTOBuilder();
    }

    public static class TransactionDTOBuilder {
        private LocalDateTime timestamp;
        private Double amount;
        private Double ceiling;
        private Double remanent;

        public TransactionDTOBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public TransactionDTOBuilder amount(Double amount) {
            this.amount = amount;
            return this;
        }

        public TransactionDTOBuilder ceiling(Double ceiling) {
            this.ceiling = ceiling;
            return this;
        }

        public TransactionDTOBuilder remanent(Double remanent) {
            this.remanent = remanent;
            return this;
        }

        public TransactionDTO build() {
            return new TransactionDTO(timestamp, amount, ceiling, remanent);
        }
    }
}
