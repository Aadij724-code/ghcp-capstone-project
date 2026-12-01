# Pet Store Business Requirements

## Document purpose

Define a small, locally runnable pet-inventory API for the capstone workflow. The Business Analyst uses this document to create traceable Jira stories; the Developer and QA agents use the same requirements for implementation and verification.

## Business goal

Provide a simple REST API that lets a pet-store operator view the available catalog, add a pet, and correct the quantity held in stock.

## Users

- **Store operator:** views the catalog, registers a pet, and updates its stock quantity.
- **Developer and QA:** run and verify the service locally using synthetic data.

## Functional requirements

### BR-001 — List pets

`GET /api/pets` returns all pets currently in the in-memory catalog as a JSON array. An empty catalog returns `200 OK` with an empty array.

### BR-002 — Get a pet

`GET /api/pets/{id}` returns the matching pet as JSON with `200 OK`. If the ID does not exist, return `404 Not Found`.

### BR-003 — Register a pet

`POST /api/pets` accepts a JSON object with:

| Field | Requirement |
|---|---|
| `name` | Required, non-blank string |
| `species` | Required, non-blank string |
| `breed` | Optional string |
| `quantityOnHand` | Required integer, zero or greater |

On success, create a generated ID and return `201 Created`, the new pet as JSON, and a `Location` header pointing to `/api/pets/{id}`. Invalid fields or malformed JSON return `400 Bad Request` and do not create a pet.

### BR-004 — Update stock quantity

`PATCH /api/pets/{id}/stock` accepts `{"quantityOnHand": <integer>}`. A valid non-negative quantity for an existing pet returns `200 OK` with the updated pet. An unknown ID returns `404 Not Found`. A negative or malformed quantity returns `400 Bad Request` and leaves the stored quantity unchanged.

## Pet response shape

```json
{
  "id": 1,
  "name": "Milo",
  "species": "cat",
  "breed": "Domestic shorthair",
  "quantityOnHand": 3
}
```

The `breed` response field may be `null` when it was not provided.

## Non-functional requirements

- Use Java 21 and Spring Boot with Maven.
- Keep the service runnable locally without a database or external service.
- Seed a small set of synthetic pets for local exploration.
- Keep the API stateless between requests; the in-memory catalog resets when the process restarts.
- Return clear JSON error details for invalid input and missing resources.
- Automated checks must be repeatable and use synthetic data.

## Out of scope

- User accounts, authentication, and authorization.
- Persistent database storage, payment processing, adoption workflows, and order management.
- Pagination, filtering, and sorting.
- Deployment to a hosted environment.

## Acceptance overview

- The four routes above behave as specified for valid and invalid requests.
- Validation failures and unknown IDs use the documented HTTP status codes.
- Stock updates do not allow negative quantities and do not alter inventory on rejected input.
- Automated tests cover the route behaviors and regression-check the catalog endpoints.
- A QA-owned Jira story covers repeatable API automation against a locally hosted service.

## Assumptions

- This is a learning/demo application, not a production inventory system.
- `quantityOnHand` is replaced with the supplied value; it is not incremented or decremented.
- The service starts with synthetic sample pets to make local GET requests immediately useful.
- Jira work is categorized with the labels `backend`, `frontend`, and `testautomation` when those workstreams are actually in scope. QA-owned automation work also receives the `QA` label.
