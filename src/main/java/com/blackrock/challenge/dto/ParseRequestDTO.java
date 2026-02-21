package com.blackrock.challenge.dto;

import java.util.List;

public record ParseRequestDTO(
    List<ExpenseDTO> expenses
) {}
