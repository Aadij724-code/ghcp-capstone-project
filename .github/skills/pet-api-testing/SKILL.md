---
name: pet-api-testing
description: Implement and validate the pet-store HTTP API with focused Spring Boot tests and repeatable local API checks.
---

# Pet API implementation and testing

- Read the BRD, story acceptance criteria, and existing code before changing behavior.
- Keep request/response DTOs, validation, and error handling explicit and consistent.
- Cover successful requests, invalid input, missing resources, and regression behavior.
- Prefer focused Spring Boot tests using the repository's configured test dependencies.
- Keep API smoke or end-to-end scripts under `testautomation/`; use synthetic data and a configurable local base URL.
- Document how to start the application and how to run tests. Do not silently skip failing checks.
