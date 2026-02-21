package com.blackrock.challenge.dto;

import java.util.List;

public record SavingsRequestDTO(
    List<ExpenseDTO> expenses,
    List<QMomentDTO> qMoments,
    List<PMomentDTO> pMoments
) {}
