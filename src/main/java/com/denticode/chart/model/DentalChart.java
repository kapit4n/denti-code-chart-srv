package com.denticode.chart.model;

import com.fasterxml.jackson.annotation.JsonManagedReference; // Import annotation
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class DentalChart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long patientId; // This links to the patient in your other service

    private LocalDate lastUpdated;

    @OneToMany(mappedBy = "dentalChart", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference // FIX: This is the forward part, so we serialize it.
    private List<Tooth> teeth = new ArrayList<>();

    @OneToMany(mappedBy = "dentalChart", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference // FIX: This is also a forward part.
    private List<TreatmentSuggestion> suggestions = new ArrayList<>();
}
