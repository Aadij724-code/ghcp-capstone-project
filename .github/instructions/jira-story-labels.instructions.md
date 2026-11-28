---
applyTo: "docs/**,**/*.story.md,**/*.requirements.md"
---

# Jira story and label rules

- Write stories as a user outcome, not as a list of implementation steps.
- Include a requirement reference, concise context, measurable acceptance criteria, dependencies, and out-of-scope notes where relevant.
- Use Jira labels as component/workstream tags: `backend`, `frontend`, and `testautomation`.
- Apply only labels that match the actual scope of the story. A story spanning multiple workstreams receives each relevant label.
- Use the `QA` label for a QA-owned story whose primary outcome is test automation or validation.
- Keep implementation stories and QA automation stories independently testable and link dependencies rather than combining unrelated outcomes.
- Do not invent defects, existing behavior, or business decisions. Record assumptions and seek clarification when they affect acceptance.
- Before creating an issue, search the target project for duplicates. Report the project key, issue key, labels, and final status after creating or editing an issue.
