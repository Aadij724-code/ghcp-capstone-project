# GitHub Copilot to Claude Code Migration

This document describes the transformation of the Pet Store AI SDLC workflow from GitHub Copilot to Claude Code.

## Overview

The workflow demonstrates a complete AI-powered SDLC using:
- **Jira** for story tracking
- **Confluence** for requirements documentation
- **GitHub** for code and PRs
- **Playwright** for browser-based testing
- **Newman/Postman** for API testing
- **Maven** for Java builds

## Changes Made

### Directory Structure

#### Before (GitHub Copilot)
```
.github/
├── agents/*.agent.md
├── skills/*/SKILL.md
├── instructions/*.instructions.md
├── hooks/*.json
└── copilot-instructions.md
```

#### After (Claude Code)
```
.claude/
├── agents/*.md
├── skills/*/skill.md
├── rules/*.md
└── settings.json
CLAUDE.md
```

### Key Transformations

1. **Agent Files**
   - `.github/agents/*.agent.md` → `.claude/agents/*.md`
   - Removed `.agent` suffix
   - Updated tool references from GitHub Copilot to Claude Code format
   - Tools: `agent` → `Agent`, `read` → `Read`, `search` → `Grep`

2. **Skills**
   - `.github/skills/*/SKILL.md` → `.claude/skills/*/skill.md`
   - Lowercase filename convention
   - Updated path references from `.github` to `.claude`

3. **Instructions → Rules**
   - `.github/instructions/*.instructions.md` → `.claude/rules/*.md`
   - Changed `applyTo:` to `path:` (already using `path` in original)
   - `personal.instructions.md` → `personal.md`
   - `jira-story-labels.instructions.md` → `jira-story-labels.md`

4. **Top-level Configuration**
   - `.github/copilot-instructions.md` → `CLAUDE.md`
   - Contains project-wide rules and conventions

5. **Hooks**
   - `.github/hooks/pre-commit-review.json` → `.claude/settings.json`
   - Same hook script, different configuration format
   - Hook script remains at `scripts/hooks/review-before-commit.ps1`

6. **MCP Configuration**
   - Updated `.vscode/mcp.json` with three servers:
     - **Atlassian MCP** - Jira and Confluence access
     - **Playwright MCP** - Browser-based testing
     - **GitHub MCP** - PR and issue management
   - Uses environment variables for credentials

### What Was Preserved

- `.github/workflows/` - CI/CD workflows remain unchanged
- `.github/PULL_REQUEST_TEMPLATE.md` - PR template preserved
- `scripts/hooks/review-before-commit.ps1` - Hook script unchanged
- All backend code, tests, and documentation

### Agents

| Role | File | Purpose |
|------|------|---------|
| Orchestrator | `orchestrator.md` | Coordinates the serial workflow |
| Business Analyst | `business-analyst.md` | Requirements and story management |
| Developer | `pet-store-developer.md` | Implementation and bug fixes |
| QA Engineer | `pet-store-qa.md` | Testing and bug reporting |
| State Tracker | `state-tracker.md` | Maintains delivery ledger |
| Senior Reviewer | `senior-reviewer.md` | PR reviews |

### Skills

| Skill | Purpose |
|-------|---------|
| `pet-confluence-context` | Read Confluence requirements |
| `pet-jira-context` | Read Jira stories |
| `pet-jira-practices` | Jira hygiene rules |
| `pet-store-delivery-workflow` | Serial delivery process |
| `pet-story-authoring` | Create Jira stories from requirements |
| `pet-docs-sync` | Sync Confluence documentation |
| `pet-api-testing` | QA testing procedures |
| `pet-bug-reporting` | Bug reporting workflow |
| `pet-status-reporting` | Status line formatting |
| `spring-boot-rest-development` | Spring Boot conventions |
| `run-sdlc` | Main workflow entry point |

## Environment Setup

### Required Environment Variables

```bash
# Atlassian (Jira + Confluence)
ATLASSIAN_EMAIL=your-email@example.com
ATLASSIAN_API_TOKEN=your-atlassian-token

# GitHub
GITHUB_PERSONAL_ACCESS_TOKEN=your-github-token
```

### MCP Server Configuration

The `.vscode/mcp.json` file configures three MCP servers:

1. **Atlassian** - Provides Jira and Confluence integration
2. **Playwright** - Browser automation for UI testing
3. **GitHub** - PR and issue management

## Usage

### Running the Workflow

```
/run-sdlc
```

Or invoke directly:
```
"Which story is next?"
"Implement the next story"
"Implement KAN-5"
```

### Workflow Steps

1. **BA** - Groom stories from Confluence requirements
2. **Select** - Pick highest-priority story
3. **DEV** - Implement, test, push, create PR
4. **BA** - Sync documentation
5. **QA** - Test with multiple tools
6. **QA** - Pass or fail with bug
7. **Bug Fix Loop** - Fix and retest (max 3 rounds)
8. **Conclusion** - Final report

## Testing the Migration

To verify the migration works:

1. ✅ Check `.claude/` structure exists
2. ✅ Verify CLAUDE.md is present
3. ✅ Confirm MCP servers configured in `.vscode/mcp.json`
4. ✅ Test environment variables are set
5. 🔄 Invoke `/run-sdlc` skill
6. 🔄 Verify agents can be called
7. 🔄 Test MCP connectivity (Jira, Confluence, GitHub)
8. 🔄 Run complete SDLC workflow on a test story

## Best Practices Applied

1. **Agent Definition** - Clear persona, tools, and rules
2. **Skill Organization** - Single responsibility, composable
3. **Path-based Rules** - Scoped to relevant files
4. **MCP Integration** - Standard server configuration
5. **Hook Validation** - Pre-commit safety checks
6. **State Management** - Centralized delivery ledger
7. **Status Reporting** - Consistent format across agents

## Differences from GitHub Copilot

| Aspect | GitHub Copilot | Claude Code |
|--------|----------------|-------------|
| Agent files | `.agent.md` | `.md` |
| Skill files | `SKILL.md` | `skill.md` |
| Config location | `.github/` | `.claude/` |
| Instructions | `copilot-instructions.md` | `CLAUDE.md` |
| Rules location | `instructions/` | `rules/` |
| Tool names | lowercase | PascalCase |
| Hook config | `.github/hooks/*.json` | `.claude/settings.json` |

## References

- [Claude Code Documentation](https://docs.anthropic.com/claude/docs/claude-code)
- [MCP Protocol](https://modelcontextprotocol.io/)
- [Atlassian MCP Server](https://github.com/modelcontextprotocol/servers/tree/main/src/atlassian)
- [Playwright MCP Server](https://github.com/modelcontextprotocol/servers/tree/main/src/playwright)
