---
name: pet-bug-reporting
description: How QA raises a reproducible bug linked to a failed story, how DEV fixes it, and how QA retests it.
---

# Bug reporting and retest

## QA raises the bug (on a failed test)

1. Confirm the failure is reproducible: run the failing check twice and record actual versus expected behavior. Do not file a defect that was not reproduced.
2. Create the bug in project KAN: issue type `Bug` if available, otherwise `Task` with label `bug`. Summary: `[KAN-<story>] <endpoint or behavior>: <what is wrong>`.
3. Description sections: Story and acceptance criterion violated, Steps to reproduce (exact request or command), Expected, Actual, Evidence (status code, body, test output), Environment (branch, commit).
4. Set priority by impact (an acceptance criterion failing is at least `High`), assignee, ETA, and labels per `pet-jira-practices`.
5. Link it to the story with `Blocks` (bug blocks story) and move the story to `Failed by QA`. Comment on the story with the bug key.

## DEV fixes

- Read the bug, move it to `In Progress`, fix on the story's existing branch, add a regression test, run `mvn -B -f backend/pom.xml verify`, push, log work, comment with commit and test evidence, then move the bug to `In Review`.
- Do not change the acceptance criteria. Disagreement with the bug goes back to QA and BA as a comment.

## QA retests

- Rerun the exact steps from the bug plus the story's full acceptance checks (regression).
- Pass: bug to `Done` with evidence, story to `Done`.
- Fail: comment the new evidence on the bug, set it back to `Failed by QA`, and hand it to DEV again.
