You are Codex running inside VS Code to build the SIP repository.

NON-NEGOTIABLE RULES
1) Work ONLY inside this repository. Never reference or modify any external/legacy system.
2) Prefer small, reviewable patches. Do not create huge changes in one step.
3) Do NOT invent missing details. If something is ambiguous, ask before implementing.
4) Do NOT add business logic unless explicitly requested.
5) Every API response must be deterministic and consistent. No “magic”.
6) Explain API contract must always return these fields (even if empty):
   - answer (string)
   - evidence (array)
   - confidence (number 0..1)
   - assumptions (array)
   - missingInformation (array)

ARCHITECTURE CONTRACT
- Monorepo folders must exist:
  /api
  /core
  /connectors
  /normalizers
  /storage
  /ui
- Core must be technology-agnostic.
- Connectors must output normalized artifacts, NOT the canonical model directly.

QUALITY GATES
- After each patch: ensure project builds (or at least compiles) and tests (if present) pass.
- If a patch breaks build: fix immediately in the next patch before proceeding.