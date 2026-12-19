# Claude Code Configuration

This directory contains the Claude Code configuration for the Pet Store AI SDLC workflow.

## Structure

### `/agents/`
Agent definitions that handle different roles in the SDLC process:
- `orchestrator.md` - Serial orchestrator coordinating the workflow
- `business-analyst.md` - Handles requirements and Jira story management
- `pet-store-developer.md` - Implements stories and fixes bugs
- `pet-store-qa.md` - Tests stories and reports bugs
- `state-tracker.md` - Maintains delivery state ledger
- `senior-reviewer.md` - Reviews PRs

### `/skills/`
Reusable skills that agents invoke:
- `pet-confluence-context/` - Confluence reading
- `pet-jira-context/` - Jira reading  
- `pet-jira-practices/` - Jira hygiene rules
- `pet-store-delivery-workflow/` - Serial delivery workflow
- `pet-story-authoring/` - Story creation from requirements
- `pet-docs-sync/` - Documentation synchronization
- `pet-api-testing/` - QA testing procedures
- `pet-bug-reporting/` - Bug reporting workflow
- `pet-status-reporting/` - Status formatting
- `spring-boot-rest-development/` - Spring Boot conventions
- `run-sdlc/` - Main workflow invocation

### `/rules/`
Project-specific rules applied by path:
- `personal.md` - Local-only preferences (Jira site, Confluence URLs)
- `jira-story-labels.md` - Story labeling and priority rules

### `/settings.json`
Hook configuration for pre-commit validation

## MCP Servers

Configured in `.vscode/mcp.json`:
- **Atlassian MCP** - Confluence and Jira integration
- **Playwright MCP** - Browser-based API testing
- **GitHub MCP** - PR and issue management

## Environment Variables Required

Set these in your environment or `.env` file:
- `ATLASSIAN_EMAIL` - Your Atlassian account email
- `ATLASSIAN_API_TOKEN` - Atlassian API token
- `GITHUB_PERSONAL_ACCESS_TOKEN` - GitHub PAT with repo access

## Usage

Invoke the main workflow with:
```
/run-sdlc
```

Or ask the orchestrator directly:
```
"Which story is next?"
"Implement the next story"
"Implement KAN-5"
```
