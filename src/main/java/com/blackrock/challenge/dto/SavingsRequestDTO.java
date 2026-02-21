package com.blackrock.challenge.dto;

import lombok.Data;

import java.util.List;

@Data
public class SavingsRequestDTO {
    private List<ExpenseDTO> expenses;
    private List<QMomentDTO> qMoments;
    private List<PMomentDTO> pMoments;
}
