# Pet Store AI SDLC Capstone Project

Demonstration of complete AI-powered Software Development Life Cycle using Claude Code with Jira, Confluence, GitHub, and automated testing.

## 🌟 Overview

This project demonstrates a full SDLC workflow orchestrated by AI agents:
- **Business Analyst** reads requirements from Confluence and grooms Jira stories
- **Developer** implements stories, runs tests, creates PRs
- **QA Engineer** tests with multiple tools and reports bugs
- **State Tracker** maintains delivery ledger
- **Orchestrator** coordinates the entire workflow

The current API requirements, architecture, and implementation plan are maintained in the [Pet-store Confluence space](https://epam-team-aadi.atlassian.net/wiki/spaces/Petstore). The repository's [business requirements file](docs/business-requirements.md) is a pointer only.

## 🔀 Branches

- **`main`** - Production branch
- **`develop`** - Integration branch
- **`GHCP-capstone`** - GitHub Copilot implementation (original)
- **`claude-capstone`** - Claude Code implementation (current) ✨

## 🚀 Quick Start (Claude Code)

### 1. Set Environment Variables
```bash
export ATLASSIAN_EMAIL="your-email@example.com"
export ATLASSIAN_API_TOKEN="your-atlassian-token"
export GITHUB_PERSONAL_ACCESS_TOKEN="your-github-pat"
```

### 2. Run the Workflow
```
/run-sdlc
```

Or ask:
```
"Which story is next?"
"Implement the highest-priority story"
"Implement KAN-5"
```

## 📂 Project Structure

```
.
├── .claude/                    # Claude Code configuration
│   ├── agents/                # Agent definitions
│   ├── skills/                # Reusable skills
│   ├── rules/                 # Path-scoped rules
│   ├── settings.json          # Hook configuration
│   ├── README.md              # Claude setup guide
│   ├── VERIFICATION.md        # Testing checklist
│   └── BEST_PRACTICES.md      # Design patterns
├── CLAUDE.md                   # Project instructions
├── MIGRATION.md                # Copilot→Claude migration guide
├── backend/                    # Spring Boot API
├── testautomation/             # QA scripts
├── docs/                       # Documentation
└── state/                      # Delivery state ledger
```

## 🤖 Agents

| Agent | Role | Key Skills |
|-------|------|-----------|
| **Orchestrator** | Workflow coordinator | Delegation, verification, status reporting |
| **Business Analyst** | Requirements & stories | Confluence/Jira reading, story authoring |
| **Developer** | Implementation | Spring Boot, testing, Git workflow |
| **QA Engineer** | Testing & validation | Multi-tool testing, bug reporting |
| **State Tracker** | Ledger maintenance | State read/write |
| **Senior Reviewer** | Code review | PR review, finding verification |

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 3, Maven
- **Testing**: JUnit, MockMvc, Playwright, Newman/Postman
- **Integration**: Jira, Confluence, GitHub
- **AI**: Claude Code with MCP servers

## 📊 Workflow

```
State Check → BA Grooming → Select Story → DEV Implement → 
Docs Sync → QA Test → Decision (Pass/Fail) → Bug Fix Loop → Conclusion
```

## 🔗 Integration Points

- **Jira**: Story tracking (project KAN)
- **Confluence**: Requirements documentation (Petstore space)
- **GitHub**: Code, PRs, reviews
- **Playwright**: Browser-based testing
- **Maven**: Build and test automation

## 📚 Documentation

- [Claude Setup](.claude/README.md) - Configuration guide
- [Migration Guide](MIGRATION.md) - Copilot to Claude transformation
- [Verification](. claude/VERIFICATION.md) - Testing checklist
- [Best Practices](.claude/BEST_PRACTICES.md) - Design patterns
- [Development Workflow](docs/development-workflow.md) - Manual workflow

## 🧪 Testing

The workflow uses multiple testing tools:
- **Maven**: Unit and integration tests
- **Smoke Script**: PowerShell API checks
- **Playwright**: Browser-based testing
- **Newman**: Postman collection runner

See [.claude/VERIFICATION.md](.claude/VERIFICATION.md) for complete testing guide.

## 🔒 Security

- Pre-commit hooks validate changes
- Secret scanning prevents credential leaks
- Branch protection on main/develop
- No credentials in code (environment variables only)

## 🤝 Contributing

1. Create feature branch from `develop`
2. Follow Jira story workflow
3. Run tests: `mvn -B -f backend/pom.xml verify`
4. Create PR to `develop` with template
5. Wait for review and QA approval

## 📖 Additional Resources

- [Jira Project](https://epam-team-aadi.atlassian.net/jira/software/projects/KAN)
- [Confluence Space](https://epam-team-aadi.atlassian.net/wiki/spaces/Petstore)
- [Claude Code Docs](https://docs.anthropic.com/claude/docs/claude-code)

## 📄 License

This is a demonstration/educational project.
