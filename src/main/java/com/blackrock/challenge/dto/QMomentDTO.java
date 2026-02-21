package com.blackrock.challenge.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QMomentDTO {

    private String title;
    private String description;
    private String category;
    private String suitableFor;

}
