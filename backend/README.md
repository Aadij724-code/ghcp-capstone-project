# Pet Store Backend

Spring Boot REST API for a small pet inventory. The service uses a seeded in-memory catalog; restarting the process resets any pets created or stock changes made through the API.

## Requirements

- Java 21
- Maven 3.9+

## Run locally

From the `backend` directory:

```powershell
mvn spring-boot:run
```

The API listens on `http://localhost:8080`.

In another terminal, run the automated API checks:

```powershell
mvn test
```

To run the end-to-end PowerShell smoke checks after the server starts:

```powershell
powershell -ExecutionPolicy Bypass -File ..\testautomation\pet-api-smoke.ps1
```

## Endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/api/pets` | List seeded and newly created pets |
| `POST` | `/api/pets` | Register a pet |

The `POST /api/pets` response still returns `Location: /api/pets/{id}`. Retrieval by that URI is not currently implemented and remains in the Jira backlog.

Invalid input returns `400 Bad Request`.
