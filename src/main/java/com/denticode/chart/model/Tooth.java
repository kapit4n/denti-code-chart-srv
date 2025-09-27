package com.denticode.chart.model;

import com.fasterxml.jackson.annotation.JsonBackReference;  // Import annotation
import com.fasterxml.jackson.annotation.JsonManagedReference; // Import annotation
import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Tooth {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer toothNumber; // Universal Numbering System (1-32)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dental_chart_id", nullable = false)
    @JsonBackReference // FIX: This is the back-reference, so we break the loop here.
    private DentalChart dentalChart;

    @OneToMany(mappedBy = "tooth", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference // FIX: This is a forward reference to its findings.
    private List<ToothFinding> findings = new ArrayList<>();
}
