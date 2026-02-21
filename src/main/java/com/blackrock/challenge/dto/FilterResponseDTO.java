package com.blackrock.challenge.dto;

import java.util.List;

public record FilterResponseDTO(
    List<TransactionDTO> valid,
    List<InvalidTransactionDTO> invalid
) {
    public static FilterResponseDTOBuilder builder() {
        return new FilterResponseDTOBuilder();
    }

    public static class FilterResponseDTOBuilder {
        private List<TransactionDTO> valid;
        private List<InvalidTransactionDTO> invalid;

        public FilterResponseDTOBuilder valid(List<TransactionDTO> valid) { this.valid = valid; return this; }
        public FilterResponseDTOBuilder invalid(List<InvalidTransactionDTO> invalid) { this.invalid = invalid; return this; }

        public FilterResponseDTO build() {
            return new FilterResponseDTO(valid, invalid);
        }
    }
}
