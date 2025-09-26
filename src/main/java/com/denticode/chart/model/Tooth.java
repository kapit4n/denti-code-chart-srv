package com.denticode.chart.model;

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
    private DentalChart dentalChart;

    @OneToMany(mappedBy = "tooth", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ToothFinding> findings = new ArrayList<>();
}
