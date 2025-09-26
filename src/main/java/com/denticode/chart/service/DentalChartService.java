package com.denticode.chart.service;

import com.denticode.chart.dto.FindingDto;
import com.denticode.chart.dto.SuggestionDto;
import com.denticode.chart.model.*;
import com.denticode.chart.repository.DentalChartRepository;
import com.denticode.chart.repository.ToothRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
public class DentalChartService {

    private final DentalChartRepository chartRepository;
    private final ToothRepository toothRepository;

    public DentalChartService(DentalChartRepository chartRepository, ToothRepository toothRepository) {
        this.chartRepository = chartRepository;
        this.toothRepository = toothRepository;
    }

    @Transactional
    public DentalChart getOrCreateChartForPatient(Long patientId) {
        return chartRepository.findByPatientId(patientId).orElseGet(() -> {
            DentalChart newChart = new DentalChart();
            newChart.setPatientId(patientId);
            newChart.setLastUpdated(LocalDate.now());

            // Initialize all 32 teeth for a new chart
            for (int i = 1; i <= 32; i++) {
                Tooth tooth = new Tooth();
                tooth.setToothNumber(i);
                tooth.setDentalChart(newChart);
                newChart.getTeeth().add(tooth);
            }
            return chartRepository.save(newChart);
        });
    }

    @Transactional
    public Tooth addFindingToTooth(Long patientId, Integer toothNumber, FindingDto findingDto) {
        DentalChart chart = getOrCreateChartForPatient(patientId);
        Tooth tooth = toothRepository.findByDentalChartAndToothNumber(chart, toothNumber)
            .orElseThrow(() -> new EntityNotFoundException("Tooth #" + toothNumber + " not found for patient."));

        ToothFinding finding = new ToothFinding();
        finding.setCondition(findingDto.getCondition());
        finding.setStatus(findingDto.getStatus());
        finding.setNotes(findingDto.getNotes());
        finding.setDateNoted(LocalDate.now());
        finding.setTooth(tooth);

        tooth.getFindings().add(finding);
        chart.setLastUpdated(LocalDate.now());

        return tooth; // Spring Data JPA will save changes on transaction commit
    }

    @Transactional
    public DentalChart addSuggestionToPlan(Long patientId, SuggestionDto suggestionDto) {
        DentalChart chart = getOrCreateChartForPatient(patientId);

        TreatmentSuggestion suggestion = new TreatmentSuggestion();
        suggestion.setDescription(suggestionDto.getDescription());
        suggestion.setToothNumber(suggestionDto.getToothNumber());
        suggestion.setPriority(suggestionDto.getPriority());
        suggestion.setStatus("Suggested");
        suggestion.setDateSuggested(LocalDate.now());
        suggestion.setDentalChart(chart);

        chart.getSuggestions().add(suggestion);
        chart.setLastUpdated(LocalDate.now());
        return chart;
    }
}
