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

**Option 1: Using .env file (recommended)**
```bash
# Copy the example file
cp .env.example .env

# Edit .env with your actual tokens
# Then Claude Code will load them automatically
```

**Option 2: Export in shell**
```bash
export CONFLUENCE_EMAIL="your-email@example.com"
export CONFLUENCE_API_TOKEN="your-confluence-token"
export CONFLUENCE_BASE_URL="https://your-org.atlassian.net"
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
