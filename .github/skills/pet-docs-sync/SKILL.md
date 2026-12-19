---
name: pet-docs-sync
description: Keep the Confluence Requirements and Implementation-plan pages current with Jira status and the repository after each delivery event.
---

# Confluence documentation sync

Run after story authoring, after DEV complete, and after QA closes or fails a story. The Business Analyst performs it.

1. Read Requirements (page 2621687) and Implementation-plan (page 2883585) with `pet-confluence-context`, plus current Jira status of every KAN story and bug with `pet-jira-context`. Inspect the repository (`backend/src`) to confirm which endpoints really exist.
2. Update only facts that changed:
   - Requirements: per-BR repository implementation, test evidence, Jira story, and Jira status columns; the implementation summary; any new or changed requirement text only when the user or Confluence owner asked for it.
   - Implementation-plan: delivery-status table (repository status, Jira status, next action), remaining work in priority order, linked open bugs, and the validation performed (exact commands and results from the agents' reports, never invented).
3. Before writing, follow the Confluence edit rules in `pet-confluence-context` (read the full page, content-format guide, space guidance, use the latest snapshot token). Stamp the "Reviewed" date with today's date.
4. Reread each page after the update and report the page URLs and version numbers.
5. Keep Jira workflow status distinct from repository implementation status. Do not assert a QA failure reason unless a Jira bug or comment states it.
