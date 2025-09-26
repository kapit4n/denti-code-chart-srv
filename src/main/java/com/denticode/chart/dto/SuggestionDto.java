package com.denticode.chart.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class SuggestionDto {
    private Integer toothNumber; // Optional

    @NotEmpty(message = "Description cannot be empty")
    private String description;

    private String priority; // e.g., "High"
}
