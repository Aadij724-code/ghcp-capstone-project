---
name: pet-api-testing
description: QA procedure for verifying a Pet Store story with Maven tests, the PowerShell smoke script, Playwright MCP, and optional Postman/Newman, with a per-test-case evidence table.
---

# QA verification of the pet-store API

Test only stories in `In Review`. Read the story's acceptance criteria with `pet-jira-context` and the Requirements page with `pet-confluence-context` first.

## Setup

1. `git fetch`, then check out the story branch named in the DEV comment; confirm `git rev-parse HEAD` matches the commit reported.
2. `mvn -B -f backend/pom.xml verify` (record test count and result).
3. Start the app in the background: `mvn -B -f backend/pom.xml spring-boot:run`, and wait until `http://localhost:8080/api/pets` returns any HTTP response. Stop it when finished.

## Tools (use at least two independent ones per story)

| Tool | Use | How |
| --- | --- | --- |
| Smoke script | Repeatable HTTP checks per endpoint | `powershell -File testautomation/pet-api-smoke.ps1 -Check <list\|get\|create\|stock>` |
| Playwright MCP (`playwright` server in `.vscode/mcp.json`) | Independent check of responses | `browser_navigate` to a GET URL and read the JSON; for POST/PATCH use `browser_run_code_unsafe` with `page.request.post/patch` and assert status and body |
| Postman / Newman | Collection-based regression, when a collection exists under `testautomation/` | `npx --yes newman run testautomation/<collection>.json --env-var baseUrl=http://localhost:8080`; if no collection exists, add one for the story's endpoints |
| MockMvc tests | DEV's tests; confirm they cover each acceptance criterion | read the test class; do not weaken assertions |

Add or extend automation under `testautomation/` when a gap exists; use synthetic data and a configurable base URL.

## Evidence

Record in the Jira story one row per acceptance criterion or edge case:

| # | Test case | Tool | Expected | Actual | Result |
| --- | --- | --- | --- | --- | --- |

Include the exact commands. Then:

- All rows pass: story to `Done`.
- Any failure: follow `pet-bug-reporting` (bug linked to story, story to `Failed by QA`).
- Never change application code to make a test pass; route it to DEV.
