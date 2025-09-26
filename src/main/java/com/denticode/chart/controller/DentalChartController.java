package com.denticode.chart.controller;

import com.denticode.chart.dto.FindingDto;
import com.denticode.chart.dto.SuggestionDto;
import com.denticode.chart.model.DentalChart;
import com.denticode.chart.service.DentalChartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/charts")
public class DentalChartController {

    private final DentalChartService chartService;

    public DentalChartController(DentalChartService chartService) {
        this.chartService = chartService;
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<DentalChart> getChartByPatientId(@PathVariable Long patientId) {
        DentalChart chart = chartService.getOrCreateChartForPatient(patientId);
        return ResponseEntity.ok(chart);
    }

    @PostMapping("/patient/{patientId}/teeth/{toothNumber}/findings")
    public ResponseEntity<?> addFinding(
            @PathVariable Long patientId,
            @PathVariable Integer toothNumber,
            @Valid @RequestBody FindingDto findingDto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(chartService.addFindingToTooth(patientId, toothNumber, findingDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/patient/{patientId}/suggestions")
    public ResponseEntity<DentalChart> addSuggestion(
            @PathVariable Long patientId,
            @Valid @RequestBody SuggestionDto suggestionDto) {
        DentalChart updatedChart = chartService.addSuggestionToPlan(patientId, suggestionDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(updatedChart);
    }
}
