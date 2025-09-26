package com.denticode.chart.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class FindingDto {
    @NotEmpty(message = "Condition cannot be empty")
    private String condition; // e.g., "Cavity", "Fracture"

    @NotEmpty(message = "Status cannot be empty")
    private String status; // e.g., "Needs Treatment"

    private String notes;
}
