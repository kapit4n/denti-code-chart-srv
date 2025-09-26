package com.denticode.chart.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data // Lombok annotation to auto-generate getters, setters, etc.
public class DentalChart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long patientId; // This links to the patient in your other service

    private LocalDate lastUpdated;

    @OneToMany(mappedBy = "dentalChart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tooth> teeth = new ArrayList<>();

    @OneToMany(mappedBy = "dentalChart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TreatmentSuggestion> suggestions = new ArrayList<>();
}