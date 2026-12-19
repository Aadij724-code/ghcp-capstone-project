---
name: pet-jira-practices
description: Jira hygiene for every agent write - assignee, ETA (due date), priority, labels, issue links, worklogs, and attributed comments.
---

# Jira practices for the Pet Store project

Apply on every create, edit, or transition in project KAN.

- **Assignee:** agents are not Jira users, so assign to the authenticated user (look up with `atlassianUserInfo`). Never leave a story, bug, or in-progress work unassigned.
- **ETA:** set the `duedate` field when a story or bug is created or started: today plus a realistic estimate (default 1 day for a story, same day for a bug). Update it with a comment if it moves.
- **Priority:** use only the project's values (Highest, High, Medium, Low, Lowest). Priority drives which story is implemented first; do not leave stories at the same priority when the requirements imply an order.
- **Labels:** `backend`, `frontend`, `testautomation`, `QA` per `.github/instructions/jira-story-labels.instructions.md`; bugs also get `bug`.
- **Links:** link a bug to its story with `createIssueLink` (type `Blocks`: the bug is the inward issue that blocks the story). Use `Relates` for related stories. Check `getIssueLinkTypes` first.
- **Comments:** start each comment with the acting role, for example `[DEV]`, `[QA]`, `[BA]`. Include branch, commit, PR URL, commands, and results, not prose summaries.
- **Worklogs:** log only time actually worked, after the work happened, on the story (or on the bug when fixing a bug). Report if the worklog tool is unavailable.
- **Transitions:** only through the status map in `pet-store-delivery-workflow`; reread the issue afterward and report the real status.
- Do not create duplicates: search the project first.
