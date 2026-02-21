package com.blackrock.challenge.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PMomentDTO {

    private String title;
    private String description;
    private String category;
    private String suitableFor;
}
