package com.blackrock.challenge.dto;

import java.util.List;

public record ValidatorResponseDTO(
    List<TransactionDTO> valid,
    List<InvalidTransactionDTO> invalid
) {
    public static ValidatorResponseDTOBuilder builder() {
        return new ValidatorResponseDTOBuilder();
    }

    public static class ValidatorResponseDTOBuilder {
        private List<TransactionDTO> valid;
        private List<InvalidTransactionDTO> invalid;

        public ValidatorResponseDTOBuilder valid(List<TransactionDTO> valid) { this.valid = valid; return this; }
        public ValidatorResponseDTOBuilder invalid(List<InvalidTransactionDTO> invalid) { this.invalid = invalid; return this; }

        public ValidatorResponseDTO build() {
            return new ValidatorResponseDTO(valid, invalid);
        }
    }
}
