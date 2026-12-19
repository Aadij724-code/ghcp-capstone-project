# Pet Store AI SDLC Capstone Project

AI-powered SDLC workflow using Claude Code with Jira, Confluence, GitHub, and automated testing.

## Quick Start

### 1. Set Environment Variables
```bash
# Copy and edit .env file
cp .env.example .env
# Edit .env with your actual tokens
```

Or export manually:
```bash
export CONFLUENCE_EMAIL="your-email@example.com"
export CONFLUENCE_API_TOKEN="your-confluence-token"
export CONFLUENCE_BASE_URL="https://your-org.atlassian.net"
export GITHUB_PERSONAL_ACCESS_TOKEN="your-github-token"
```

### 2. Run the Workflow
```
/run-sdlc
```

Or ask:
```
"Which story is next?"
"Implement KAN-5"
```

## Branches

- **`main`** - Production
- **`develop`** - Integration
- **`GHCP-capstone`** - GitHub Copilot implementation
- **`claude-capstone`** - Claude Code implementation (current)

## Project Structure

```
├── .claude/              # Claude Code configuration (agents, skills, rules)
├── CLAUDE.md             # Project instructions
├── backend/              # Spring Boot API
├── testautomation/       # QA automation scripts
├── docs/                 # Documentation
└── state/                # Delivery state ledger
```

## Agents

- **Orchestrator** - Coordinates workflow
- **Business Analyst** - Requirements & Jira stories
- **Developer** - Implementation
- **QA Engineer** - Testing & bugs
- **State Tracker** - Delivery ledger
- **Senior Reviewer** - Code review

## Workflow

```
State Check → BA Grooming → Select Story → DEV Implement → 
Docs Sync → QA Test → Decision → Bug Fix Loop → Conclusion
```

## Tech Stack

- **Backend**: Java 21, Spring Boot 3, Maven
- **Testing**: JUnit, Playwright, Newman/Postman
- **Integration**: Jira, Confluence, GitHub
- **AI**: Claude Code with MCP servers

## Resources

- [Jira Project](https://epam-team-aadi.atlassian.net/jira/software/projects/KAN)
- [Confluence Space](https://epam-team-aadi.atlassian.net/wiki/spaces/Petstore)
- [Claude Config](.claude/README.md)
