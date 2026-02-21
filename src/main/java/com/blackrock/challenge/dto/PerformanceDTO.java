package com.blackrock.challenge.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PerformanceDTO {
    private String time;
    private String memory;
    private int threads;
}
