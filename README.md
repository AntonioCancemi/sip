# SIP — System Intelligence Platform

SIP is a read-only, sidecar platform that analyzes legacy code/config/DB artifacts and produces:
- a canonical system model (CSM)
- dependency graph & impact analysis
- explainable Q&A with evidence + confidence

## Repo structure
- /api          Spring Boot backend (REST API)
- /core         Canonical System Model (CSM) + shared domain
- /connectors   Technology-specific extractors producing normalized artifacts
- /normalizers  Mapping artifacts -> CSM
- /storage      DB/migrations/storage utilities
- /ui           React (Vite + TS) UI: Map / Analyze / Explain

> Scaffolding only: each directory currently contains a `.keep` placeholder so subsequent steps can layer in actual implementations.

## Non-negotiable constraints
- Read-only: never modify or execute the legacy system
- Explainable: every answer must include evidence + confidence
- Deterministic: same input -> same output



