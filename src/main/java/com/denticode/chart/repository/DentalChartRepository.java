package com.denticode.chart.repository;

import com.denticode.chart.model.DentalChart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DentalChartRepository extends JpaRepository<DentalChart, Long> {
    Optional<DentalChart> findByPatientId(Long patientId);
}
