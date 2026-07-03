# Architecture

## Overview

**denti-code-chart-srv** manages patient dental charts (odontograms) within the denti-code platform. Each chart tracks all 32 teeth, clinical findings, and treatment suggestions.

```
┌──────────────────────────────────────────────────┐
│              denti-code-chart-srv                 │
│          Spring Boot 3.2.5 · Java 17             │
│          (port 8080)                             │
│                                                   │
│  ┌────────────────────────────────────────────┐  │
│  │  DentalChartController                      │  │
│  │  GET  /api/charts/patient/{patientId}       │  │
│  │  POST /api/charts/patient/{patientId}/teeth │  │
│  │       /{toothNumber}/findings               │  │
│  │  POST /api/charts/patient/{patientId}/      │  │
│  │       suggestions                           │  │
│  └──────────────────┬─────────────────────────┘  │
│                     │                             │
│  ┌──────────────────▼─────────────────────────┐  │
│  │  DentalChartService (@Transactional)        │  │
│  │  - getOrCreateChartForPatient               │  │
│  │    (auto-initializes 32 teeth)              │  │
│  │  - addFindingToTooth                        │  │
│  │  - addSuggestionToPlan                      │  │
│  └──────────────────┬─────────────────────────┘  │
│                     │                             │
│  ┌──────────────────▼─────────────────────────┐  │
│  │  Repositories (Spring Data JPA)             │  │
│  │  DentalChartRepository                      │  │
│  │  ToothRepository                            │  │
│  └──────────────────┬─────────────────────────┘  │
│                     │                             │
│  ┌──────────────────▼─────────────────────────┐  │
│  │  H2 In-Memory Database                      │  │
│  │  (jdbc:h2:mem:dentalchartdb)               │  │
│  └────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────┘
```

## Project Structure

```
src/main/java/com/denticode/chart/
  ChartApplication.java           # Entry point (@SpringBootApplication)
  controller/
    DentalChartController.java    # REST endpoints
  dto/
    FindingDto.java               # Input validation for findings
    SuggestionDto.java            # Input validation for suggestions
  model/
    DentalChart.java              # Root entity (1 per patient)
    Tooth.java                    # Tooth entity (32 per chart)
    ToothFinding.java             # Clinical finding on a tooth
    TreatmentSuggestion.java      # Treatment plan suggestion
  repository/
    DentalChartRepository.java    # JPA repository
    ToothRepository.java          # JPA repository
  service/
    DentalChartService.java       # Business logic
src/main/resources/
  application.properties          # H2 config, JPA settings
```

## Domain Model

```
DentalChart
├── id: Long (PK)
├── patientId: Long (unique)
├── lastUpdated: LocalDate
├── teeth: List<Tooth> (1..32)
│   └── Tooth
│       ├── id: Long (PK)
│       ├── toothNumber: Integer (1-32, Universal Numbering System)
│       └── findings: List<ToothFinding>
│           └── ToothFinding
│               ├── id: Long (PK)
│               ├── condition: String (Cavity, Fracture, etc.)
│               ├── status: String (Observed, Treated, etc.)
│               ├── notes: String (optional)
│               └── dateNoted: LocalDate
└── suggestions: List<TreatmentSuggestion>
    └── TreatmentSuggestion
        ├── id: Long (PK)
        ├── toothNumber: Integer (optional)
        ├── description: String
        ├── status: String (Suggested → Accepted → In Progress → Completed)
        ├── priority: String (High, Medium, Low)
        └── dateSuggested: LocalDate
```

## API Routes

| Method | Endpoint                                              | Description                        |
|--------|-------------------------------------------------------|------------------------------------|
| GET    | `/api/charts/patient/{patientId}`                    | Get or create chart for patient    |
| POST   | `/api/charts/patient/{patientId}/teeth/{toothNumber}/findings` | Add clinical finding  |
| POST   | `/api/charts/patient/{patientId}/suggestions`        | Add treatment suggestion           |
