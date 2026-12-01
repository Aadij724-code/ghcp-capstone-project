---
name: pet-store-delivery-workflow
description: Coordinate Jira story selection, implementation tasks and worklogs, pull-request review, and QA transitions for the Pet Store project.
---

# Pet Store delivery workflow

## Jira context

- Resolve the Jira site and project from user-provided or local-only instructions; verify access before reading or writing issues.
- Read the project's valid issue types, priority and severity fields, and workflow statuses before transitioning or creating work.
- Never guess an unavailable field, status, issue type, or permission.

## Implementation

1. Select the highest-priority unblocked ready Story from the project's backlog. Respect Jira's configured priority ordering and story dependencies.
2. Read the Story and BRD before changing code.
3. Transition the Story to the project's active status and create one implementation sub-task beneath it. If the workflow cannot express this, report the blocker instead of creating detached work.
4. Work on a personal branch based on the latest `develop`.
5. Log only actual time spent against the implementation sub-task. Never estimate time entries.
6. Test, commit, push, and open a PR targeting `develop`; link the Jira Story.
7. After the PR is pushed, hand it to the Senior Reviewer for a local-diff and GitHub-browser review. Do not merge.

## QA

- Begin validation only when a Story enters `QA Review`.
- Run relevant Maven and API automation, add repeatable synthetic-data automation where needed, and record exact evidence.
- Transition a passing Story to the configured completed state only when every acceptance criterion is verified.
- Transition a failing Story to the configured `Failed` state and record reproducible evidence. If no such status is configured, leave it in QA Review and report the limitation.
