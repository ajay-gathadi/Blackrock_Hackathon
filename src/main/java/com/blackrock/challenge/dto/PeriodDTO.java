package com.blackrock.challenge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record PeriodDTO(
    Double fixed,
    Double extra,
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime start,
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime end
) {}
