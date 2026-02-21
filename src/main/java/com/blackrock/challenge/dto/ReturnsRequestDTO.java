package com.blackrock.challenge.dto;

import java.util.List;

public record ReturnsRequestDTO(
    int age,
    double wage,
    double inflation,
    List<PeriodDTO> q,
    List<PeriodDTO> p,
    List<PeriodDTO> k,
    List<TransactionDTO> transactions
) {
    public static ReturnsRequestDTOBuilder builder() {
        return new ReturnsRequestDTOBuilder();
    }

    public static class ReturnsRequestDTOBuilder {
        private int age;
        private double wage;
        private double inflation;
        private List<PeriodDTO> q;
        private List<PeriodDTO> p;
        private List<PeriodDTO> k;
        private List<TransactionDTO> transactions;

        public ReturnsRequestDTOBuilder age(int age) { this.age = age; return this; }
        public ReturnsRequestDTOBuilder wage(double wage) { this.wage = wage; return this; }
        public ReturnsRequestDTOBuilder inflation(double inflation) { this.inflation = inflation; return this; }
        public ReturnsRequestDTOBuilder q(List<PeriodDTO> q) { this.q = q; return this; }
        public ReturnsRequestDTOBuilder p(List<PeriodDTO> p) { this.p = p; return this; }
        public ReturnsRequestDTOBuilder k(List<PeriodDTO> k) { this.k = k; return this; }
        public ReturnsRequestDTOBuilder transactions(List<TransactionDTO> transactions) { this.transactions = transactions; return this; }

        public ReturnsRequestDTO build() {
            return new ReturnsRequestDTO(age, wage, inflation, q, p, k, transactions);
        }
    }
}
