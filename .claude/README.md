# Claude Code Configuration

## Structure

- `/agents/` - 6 agents (orchestrator, BA, developer, QA, state-tracker, reviewer)
- `/skills/` - 11 reusable skills
- `/rules/` - Project rules (personal.md for local config, jira-story-labels.md)
- `settings.json` - Pre-commit hook configuration

## MCP Servers

Configured in `.vscode/mcp.json`:
- **Atlassian** - Jira and Confluence
- **Playwright** - Browser testing
- **GitHub** - PR management

## Environment Variables

Set these before running:
```bash
export ATLASSIAN_EMAIL="your-email@example.com"
export ATLASSIAN_API_TOKEN="your-atlassian-token"
export GITHUB_PERSONAL_ACCESS_TOKEN="your-github-token"
```

## Usage

```
/run-sdlc
```

Or:
```
"Which story is next?"
"Implement KAN-5"
```
