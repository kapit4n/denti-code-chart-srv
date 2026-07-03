# denti-code-chart-srv

Dental chart (odontogram) microservice for the denti-code platform. Manages per-patient dental charts with 32-tooth tracking, clinical findings, and treatment suggestions.

## System Diagram

```
Appointments Svc ──► Chart Srv ──► H2 Database
                       │
                  GET /api/charts/patient/{id}
                       │
                  POST .../findings
                  POST .../suggestions
```

## Data Model

```
                    ┌──────────────────┐
                    │   DentalChart    │
                    │   ────────────   │
                    │ patientId (unique)│
                    └────────┬─────────┘
                             │
               ┌─────────────┼─────────────┐
               │ 1..32       │             │
         ┌─────▼──────┐  ┌──▼──────────┐
         │   Tooth    │  │ Treatment   │
         │   ───────  │  │ Suggestion  │
         │ toothNumber│  │ description │
         └─────┬──────┘  │ priority    │
               │         └─────────────┘
         ┌─────▼──────┐
         │ ToothFinding│
         │ condition   │
         │ status      │
         │ notes       │
         └────────────┘
```

## Key Features

- **Auto-initialized Charts** — creates a chart with all 32 teeth when first accessed
- **Clinical Findings** — record conditions (Cavity, Fracture, Missing, Implant) with status per tooth
- **Treatment Suggestions** — plan procedures with priority and status tracking
- **Standard Numbering** — uses Universal Numbering System (1-32)

## Getting Started

```bash
./mvnw spring-boot:run
```

Server starts on `http://0.0.0.0:8080`. H2 Console at `/h2-console`.

## Docs

- [Architecture](./ARCHITECTURE.md)
- [Tech Stack](./TECH_STACK.md)
