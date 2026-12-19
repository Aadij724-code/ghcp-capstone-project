---
applyTo: "docs/**,**/*.story.md,**/*.requirements.md"
---

# Jira story and label rules

- Use the current Pet-store Confluence Requirements page as the requirement source and include its BR ID and link in each Jira story. The repository BRD file is only a pointer.
- Write stories as a user outcome, not as a list of implementation steps.
- Include a requirement reference, concise context, measurable acceptance criteria, dependencies, and out-of-scope notes where relevant.
- Use Jira labels as component/workstream tags: `backend`, `frontend`, and `testautomation`.
- Apply only labels that match the actual scope of the story. A story spanning multiple workstreams receives each relevant label.
- Use the `QA` label for a QA-owned story whose primary outcome is test automation or validation.
- Keep implementation stories and QA automation stories independently testable and link dependencies rather than combining unrelated outcomes.
- Set a Jira priority using the project's allowed priority values and document the business rationale in the description. If Confluence gives no urgency ordering, use the project's neutral/default priority rather than inferring priority from requirement numbering.
- Set severity only if the project defines a severity field for that issue type. Use its configured impact scale; do not invent values or substitute a label for severity. Report when severity is not applicable or cannot be set.
- Descriptions must include requirement IDs and context, a user outcome, observable acceptance criteria, dependencies, assumptions, and out-of-scope behavior.
- Do not invent defects, existing behavior, or business decisions. Record assumptions and seek clarification when they affect acceptance.
- Before creating an issue, search the target project for duplicates. Report the project key, issue key, labels, and final status after creating or editing an issue.
