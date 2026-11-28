---
name: pet-story-authoring
description: Create traceable Jira stories from the pet-store BRD with testable acceptance criteria and consistent workstream labels.
---

# Pet-store story authoring

1. Run this workflow whenever `docs/business-requirements.md` is added or changed. Compare the changed requirements with current Jira coverage and create or update only the affected stories.
2. Read `docs/business-requirements.md` and identify the requirement IDs in scope.
3. Resolve and verify the Jira site and project from the user's local instructions or request. Inspect project issue types, allowed priorities, severity fields, and statuses.
4. Search the selected Jira project for existing epics and stories before creating anything.
5. Split backend behavior from QA automation when each can be independently accepted.
6. Describe each story in user-outcome language and include:
   - requirement IDs and context;
   - acceptance criteria phrased as observable outcomes;
   - relevant dependencies and out-of-scope behavior;
   - labels that reflect the actual workstream.
7. Set issue type to Story and write a complete description. Assign a project-valid priority with a rationale; use the neutral/default priority when no urgency is specified. Set severity only when the project configures it for Stories and a supported value is clear.
8. Use `backend`, `frontend`, and `testautomation` as workstream labels. Use `QA` for a QA-owned automation story.
9. Leave new stories in the backlog/To Do state. Link dependencies where supported.
10. Reread the final Jira records and confirm issue type, summary, description, priority, severity when applicable, labels, dependencies, and status. Report unresolved assumptions.

Do not state that an endpoint is broken unless its actual behavior has been reproduced.
