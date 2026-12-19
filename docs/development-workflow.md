# Development workflow

## Business requirements and Jira

The [Pet-store Confluence Requirements page](https://epam-team-aadi.atlassian.net/wiki/spaces/Petstore/pages/2621687/Requirements.md) is the authoritative business requirements source. `docs/business-requirements.md` is only a pointer. Before implementation, QA, review, or story authoring, read the current Confluence page and the linked Jira story through the authenticated Atlassian MCP. Do not use a stale repository copy or switch sites if MCP access is unavailable.

When requirements change in Confluence, run the Pet Store Business Analyst before merging the requirement change. The agent compares affected requirement IDs with KAN stories and reconciles existing coverage or creates missing Stories only as authorized. It uses project-valid priority and severity settings and reports unresolved fields or assumptions. For Confluence edits, read the current full page, check space guidance and the HTML format guide, update with the latest snapshot token, and verify the resulting page.

## Serial agent workflow

Run the `Pet Store Serial Orchestrator` (prompt: `run-sdlc`). It runs one story at a time: BA grooms stories and docs, DEV implements (`In Progress`, then `In Review` as DEV complete), BA syncs Confluence, QA tests and passes (`Done`) or fails (`Failed by QA` plus a linked bug), DEV fixes bugs, QA retests, and the orchestrator concludes with the story, test cases, bugs, and PR. Details and the Jira status map are in `.github/skills/pet-store-delivery-workflow/SKILL.md`. The status after every step is printed in chat and recorded in `state/delivery-state.md`. A parallel orchestrator is planned separately.

## Implementation

1. Install the local branch-protection hooks:

   ```powershell
   powershell -ExecutionPolicy Bypass -File scripts/install-git-hooks.ps1
   ```

2. The Developer implements on a personal branch based on the latest `develop`, runs `mvn -B -f backend/pom.xml verify`, pushes, and opens a PR targeting `develop`.
3. Do not merge until QA evidence is recorded; merging is a human action.

The Git hooks are local safeguards and must be installed per clone. GitHub branch protection and required approving reviews must also be configured in repository settings; a workflow file cannot enforce human approval by itself.

## QA

QA starts when a Story reaches `In Review`. Run the Maven tests, `testautomation/pet-api-smoke.ps1 -Check <list|get|create|stock>`, and a second tool (Playwright MCP or Postman/Newman), and record each test case against the acceptance criteria. A passing Story moves to `Done`; a failing Story moves to `Failed by QA` with a linked, reproducible bug.

## GitHub Actions

- The checked-in `pr-tests.yml` workflow runs Maven verification and the API smoke script only for pull requests targeting `main` whose source branch is `develop`. It does not run on a schedule, validate PRs targeting `develop`, or verify Jira/Confluence story traceability.
- Repository administrators must configure branch protection to require the validation checks and approving review before merge.
