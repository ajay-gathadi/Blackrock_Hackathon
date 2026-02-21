package com.blackrock.challenge.dto;

public record PerformanceDTO(
    String time,
    String memory,
    int threads
) {
    public static PerformanceDTOBuilder builder() {
        return new PerformanceDTOBuilder();
    }

    public static class PerformanceDTOBuilder {
        private String time;
        private String memory;
        private int threads;

        public PerformanceDTOBuilder time(String time) { this.time = time; return this; }
        public PerformanceDTOBuilder memory(String memory) { this.memory = memory; return this; }
        public PerformanceDTOBuilder threads(int threads) { this.threads = threads; return this; }

        public PerformanceDTO build() {
            return new PerformanceDTO(time, memory, threads);
        }
    }
}
