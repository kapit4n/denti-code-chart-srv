package com.denticode.chart.model;

import com.fasterxml.jackson.annotation.JsonBackReference; // Import annotation
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class TreatmentSuggestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dental_chart_id", nullable = false)
    @JsonBackReference // FIX: This is the back-reference to the DentalChart.
    private DentalChart dentalChart;

    private Integer toothNumber;

    @Column(nullable = false)
    private String description; // e.g., "Composite Filling", "Root Canal Therapy", "Crown"

    private String status; // "Suggested", "Accepted", "In Progress", "Completed"
    private String priority; // "High", "Medium", "Low"
    private LocalDate dateSuggested;
}