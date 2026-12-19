---
name: spring-boot-rest-development
description: Spring Boot 3 / Java 21 REST implementation conventions for the Pet Store DEV agent, adapted from the github/awesome-copilot springboot instructions (MIT).
---

# Spring Boot REST development

Adapted from [github/awesome-copilot `springboot.instructions.md`](https://github.com/github/awesome-copilot/blob/main/instructions/springboot.instructions.md) and tuned to this project. Keep the code as small as the story allows.

## Structure

- Package root `com.example.petstore`: `model` (records), `service` (in-memory logic), `web` (controllers, error handling).
- Controllers stay thin and delegate to a `@Service`. Use constructor injection with `private final` fields.
- Store pets in a process-local `ConcurrentHashMap`; seed synthetic pets Milo (id 1, cat) and Luna (id 2, dog) for NFR-003. No database, no external services.

## API behavior

- Request DTOs as records with Bean Validation (`@NotBlank`, `@Min(0)`, `@Size`) and `@Valid` on the body.
- One `@RestControllerAdvice` maps validation errors, malformed JSON, and a `PetNotFoundException` to JSON bodies like `{"error": "validation_error"}` or `{"error": "not_found"}` with 400 or 404.
- Return `ResponseEntity.created(URI)` for POST with a `Location` header.
- Do not add dependencies the story does not need.

## Tests

- One focused `@SpringBootTest` + `@AutoConfigureMockMvc` class per story under `backend/src/test/java`. Cover the success path, each acceptance-criterion failure case (400, 404), and any regression case a bug exposed.
- Use `@DirtiesContext` when a test mutates the in-memory catalog.

## Verify

- Gate: `mvn -B -f backend/pom.xml verify`. Use `mvn -B -f backend/pom.xml test` only for faster inner loops.
- Run locally: `mvn -B -f backend/pom.xml spring-boot:run` (port 8080).
- Logging via SLF4J only; no `System.out`.
