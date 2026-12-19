---
name: pet-jira-context
description: Find and read current Pet Store Jira stories for specified requirements, endpoints, or delivery work.
---

# Pet Store Jira context

- Use the authenticated Atlassian MCP and the Jira site/project configured in the local-only workspace instructions. Verify access to the configured project before searching or reading issues.
- Search the project for the supplied BR IDs, endpoint paths, related story titles, and existing linked work before proposing or creating stories.
- Read each relevant issue's full description and record its issue key, type, status, priority, labels, dependencies, and links. Do not infer completion from source code or test results.
- Before creating or transitioning issues, inspect the project's available issue types, allowed priority/severity fields, and actual workflow statuses/transitions. Never invent field values or statuses.
- Keep implementation stories, manual QA validation stories, and QA automation stories distinct when they have separate outcomes. Check existing Jira issues first to avoid duplicates.
- If the Jira MCP or configured project is unavailable, stop and report the exact access failure. Do not switch sites or ask the user to paste credentials.
- This skill retrieves context; it does not authorize issue creation, edits, or status transitions. Use the user's request and the Pet Store story-authoring/delivery workflow for any write action, then reread changed issues.
