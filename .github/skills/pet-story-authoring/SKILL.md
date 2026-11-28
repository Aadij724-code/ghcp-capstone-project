---
name: pet-story-authoring
description: Create traceable Jira stories from the pet-store BRD with testable acceptance criteria and consistent workstream labels.
---

# Pet-store story authoring

1. Read `docs/business-requirements.md` and identify the requirement IDs in scope.
2. Search the selected Jira project for existing epics and stories before creating anything.
3. Split backend behavior from QA automation when each can be independently accepted.
4. Describe each story in user-outcome language and include:
   - requirement IDs and context;
   - acceptance criteria phrased as observable outcomes;
   - relevant dependencies and out-of-scope behavior;
   - labels that reflect the actual workstream.
5. Use `backend`, `frontend`, and `testautomation` as workstream labels. Use `QA` for a QA-owned automation story.
6. Confirm the final issue type, summary, labels, and status in Jira; report any unresolved assumptions.

Do not state that an endpoint is broken unless its actual behavior has been reproduced.
