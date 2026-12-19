---
name: pet-store-delivery-workflow
description: Serial Pet Store delivery flow (BA, DEV, QA, bug fix, retest, conclusion), the Jira status map, handoff contract, and who owns each Jira transition.
---

# Pet Store serial delivery workflow

One story at a time, one agent at a time. The orchestrator runs these steps in order and never starts a step before the previous one has reported.

## Jira status map (project KAN, site from local-only instructions)

Every status below is a global transition in the KAN workflow. Re-check with `getTransitionsForJiraIssue` before the first transition; if a status is missing, stop and report it. To rename a status later, change only this table.

| Meaning | Jira status | Set by |
| --- | --- | --- |
| Ready backlog | `To Do` | BA |
| DEV working | `In Progress` | DEV, when work starts |
| DEV complete, ready for QA | `In Review` | DEV, after tests pass and the branch/PR is pushed |
| QA passed, story closed | `Done` | QA only |
| QA failed, bug raised | `Failed by QA` | QA only |

Bugs follow the same statuses. The project has no `Bug` issue type, so a bug is a `Task` with the label `bug` (use `Bug` if the project ever adds it).

## Steps

1. **BA** reads Confluence Requirements and Implementation-plan plus Jira, then creates or updates stories (`pet-story-authoring`). Output: ranked ready-story list.
2. **Orchestrator** picks the story: highest priority first, then lowest key; skip stories with open blockers or status other than `To Do`. A request such as "which story is next?" is answered with this ranked list before anything starts.
3. **DEV** moves the story to `In Progress`, sets assignee and ETA (`pet-jira-practices`), implements it (`spring-boot-rest-development`), runs `mvn -B -f backend/pom.xml verify`, pushes the branch, opens a PR to `develop`, logs actual work, and moves the story to `In Review` (DEV complete).
4. **BA** syncs the Confluence Requirements and Implementation-plan pages (`pet-docs-sync`).
5. **QA** tests only stories in `In Review` (`pet-api-testing`), recording each test case and result in Jira.
6. **QA** decides: all acceptance criteria pass moves the story to `Done`; any failure moves it to `Failed by QA` and raises a linked bug (`pet-bug-reporting`).
7. **DEV** fixes each open bug on the same branch, moves the bug to `In Review`, and QA retests the bug and the story. Pass closes the bug and the story; fail repeats this step. After 3 failed rounds, stop and ask the user.
8. **BA** syncs the Confluence pages again, then the **orchestrator** concludes: story completed, test cases run with results, linked bugs, PR, docs updated.

Nobody merges a PR. Merging stays with a human.

## Handoff contract

Every agent's final reply starts with one line in the format from the `pet-status-reporting` skill, followed by facts only: Jira keys, statuses actually read back from Jira, branch, commit, PR URL, exact commands and their results. Anything not verified is labeled `unverified`.

## Rules

- Read Confluence and Jira through the authenticated Atlassian MCP; if it is unavailable, stop and report the blocker.
- Never guess a status, field value, or transition id; never fabricate worklogs, test results, or links.
- Reread each Jira issue after changing it and report the actual status.
