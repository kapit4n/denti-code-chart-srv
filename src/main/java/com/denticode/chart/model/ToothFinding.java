package com.denticode.chart.model;

import com.fasterxml.jackson.annotation.JsonBackReference; // Import annotation
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class ToothFinding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tooth_id", nullable = false)
    @JsonBackReference // FIX: This is the back-reference to the Tooth.
    private Tooth tooth;

    @Column(nullable = false)
    private String condition; // e.g., "Cavity", "Fracture", "Missing", "Implant"

    @Column(nullable = false)
    private String status; // e.g., "Observed", "Treated", "Needs Treatment"

    private String notes;

    private LocalDate dateNoted;

}