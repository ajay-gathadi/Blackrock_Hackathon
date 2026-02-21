package com.blackrock.challenge.dto;

import lombok.Data;

import java.util.List;

@Data
public class ParseRequestDTO {
    private List<ExpenseDTO> expenses;
}
