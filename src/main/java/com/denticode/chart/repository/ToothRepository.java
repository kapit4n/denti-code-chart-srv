package com.denticode.chart.repository;

import com.denticode.chart.model.DentalChart;
import com.denticode.chart.model.Tooth;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ToothRepository extends JpaRepository<Tooth, Long> {
    Optional<Tooth> findByDentalChartAndToothNumber(DentalChart dentalChart, Integer toothNumber);
}
