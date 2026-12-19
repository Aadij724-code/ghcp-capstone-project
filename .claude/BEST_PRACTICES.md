# Claude Code Best Practices Applied

This document outlines the Claude Code best practices applied in this migration.

## Agent Design

### 1. Clear Separation of Concerns
Each agent has a single, well-defined role:
- **Orchestrator**: Coordinates workflow, delegates tasks
- **Business Analyst**: Requirements and documentation
- **Developer**: Implementation and bug fixes
- **QA**: Testing and verification
- **State Tracker**: Ledger maintenance
- **Senior Reviewer**: Code review

### 2. Explicit Tool Declarations
Agents declare required tools in frontmatter:
```yaml
---
name: Agent Name
tools: ['Agent', 'Read', 'Grep', 'Glob']
---
```

### 3. Skill Composition
Agents load skills for domain knowledge rather than duplicating instructions:
```markdown
Load and follow the `pet-store-delivery-workflow` skill
```

### 4. Delegation Pattern
Orchestrator delegates to specialized agents rather than doing work itself:
```markdown
Give each agent the story key, the exact step, the inputs it needs
```

## Skill Organization

### 1. Single Responsibility
Each skill covers one aspect:
- Context skills: Read external systems
- Practice skills: Hygiene and conventions
- Workflow skills: Process definitions
- Domain skills: Technical implementation

### 2. Composability
Skills reference other skills:
```markdown
# Skills to load
- `pet-confluence-context` and `pet-jira-context` before any work
```

### 3. Clear Entry Points
Skills document when to invoke them:
```markdown
Run after story authoring, after DEV complete, and after QA closes or fails a story.
```

### 4. Verification Requirements
Skills specify what evidence to collect:
```markdown
Report page URLs and versions. Reread each issue after changing it.
```

## Rules Configuration

### 1. Path-Based Scoping
Rules apply to specific file patterns:
```yaml
---
path: "docs/**,**/*.story.md,**/*.requirements.md"
---
```

### 2. Local vs Shared
- `personal.md`: Local-only settings (credentials, URLs)
- `jira-story-labels.md`: Shared conventions
- `CLAUDE.md`: Project-wide rules

### 3. Environment Variables
Never hardcode credentials:
```json
"ATLASSIAN_API_TOKEN": "${env:ATLASSIAN_API_TOKEN}"
```

## MCP Integration

### 1. Standard Server Configuration
Use official MCP servers:
```json
{
  "servers": {
    "atlassian": {
      "command": "npx",
      "args": ["-y", "@modelcontextprotocol/server-atlassian"]
    }
  }
}
```

### 2. Environment-Based Auth
Credentials via environment variables:
```json
"env": {
  "ATLASSIAN_API_TOKEN": "${env:ATLASSIAN_API_TOKEN}"
}
```

### 3. Multiple Server Types
Separate servers for different concerns:
- Atlassian: Business systems (Jira, Confluence)
- Playwright: Browser testing
- GitHub: Version control

## Hooks and Validation

### 1. Pre-Tool-Use Hooks
Validate before destructive operations:
- Check branch name
- Verify files staged
- Scan for secrets
- Run tests

### 2. Smart Secret Detection
Distinguish real secrets from documentation:
```powershell
# Match actual secret prefixes
$secretPattern = '(?i)(ATATT[A-Za-z0-9]{20,}|ghp_[A-Za-z0-9]{30,})'

# Exclude documentation
$_ -notmatch '\$\{env:|your-|example\.'
```

### 3. Progressive Checks
Fast checks first, slow checks last:
1. Branch name (instant)
2. Staged files (instant)
3. Secret scan (fast)
4. Backend tests (slow, only if backend changed)

## State Management

### 1. Centralized Ledger
Single source of truth for delivery state:
```markdown
state/delivery-state.md
├── Stories table
└── Activity log
```

### 2. Append-Only Log
Activity log never deletes, only appends:
```
Time | Step | Agent | Story | Action | Result
```

### 3. Verification Requirements
State Tracker writes only verified facts:
```markdown
Mark any field `unverified` when the reporting agent gave no evidence
```

## Status Reporting

### 1. Consistent Format
All agents use same status line:
```
STATUS | step X/8 | ROLE | KEY | Before -> After | result | next: step
```

### 2. Status Board
Tabular view after each step:
```
| Story | Priority | Status | Assignee | Branch | Tests | Bugs |
```

### 3. Evidence Links
Every status includes verifiable evidence:
- Jira keys and status
- Commit hashes
- PR URLs
- Command output

## Workflow Patterns

### 1. Serial Execution
One agent at a time, one story at a time:
```markdown
Never runs agents concurrently. Resume an in-flight story instead of starting another.
```

### 2. Verification at Handoffs
Each agent verifies inputs before starting:
```markdown
Confirm the story is `To Do`; the orchestrator names the story.
```

### 3. Explicit State Transitions
Only allowed status changes:
```
To Do → In Progress → In Review → Done
                    → Failed by QA (with bug)
```

### 4. Bug Fix Loop
Bounded iteration to prevent infinite loops:
```markdown
Maximum 3 rounds, then stop and ask the user.
```

## Error Handling

### 1. Stop on Blocker
Never fabricate or work around missing access:
```markdown
If MCP access is unavailable, stop and report the blocker
```

### 2. Explicit vs Implicit Failures
Distinguish between blockers and failures:
- Blocker: Can't proceed (MCP down, no access)
- Failure: Tests failed, QA found bugs

### 3. Report Unverified Items
Track what wasn't confirmed:
```markdown
Record unverified items as `unverified`; do not repeat them as fact
```

## Documentation

### 1. README per Major Directory
- `.claude/README.md`: Configuration overview
- Each skill directory could have context

### 2. Migration Documentation
- `MIGRATION.md`: Transformation details
- `VERIFICATION.md`: Testing checklist
- `BEST_PRACTICES.md`: Design decisions

### 3. Inline Guidance
Skills include examples and patterns:
```markdown
## Example
STATUS | step 3/8 | DEV | KAN-5 | In Progress -> In Review | ok
```

## Security

### 1. No Credentials in Code
All sensitive data via environment:
```bash
ATLASSIAN_EMAIL=
ATLASSIAN_API_TOKEN=
GITHUB_PERSONAL_ACCESS_TOKEN=
```

### 2. Hook-Based Validation
Automatic checks before commits:
- Secret scanning
- Branch protection
- File validation

### 3. Read-Only Context
Agents read Confluence/Jira; don't store locally:
```markdown
Treat `docs/business-requirements.md` as a pointer only
```

## Testing Strategy

### 1. Multiple Independent Tools
QA uses at least 2 tools per story:
- Maven tests (unit)
- Smoke script (integration)
- Playwright (browser)
- Newman (collection)

### 2. Test Evidence Table
Every test case documented:
```
| # | Test case | Tool | Expected | Actual | Result |
```

### 3. Regression Coverage
Bugs require regression tests:
```markdown
Fix on the story's branch with a regression test
```

## Git Workflow

### 1. Branch Naming Convention
```
feature/kan-<n>-<slug>
```

### 2. Commit Message Format
```
KAN-<n>: <description>

<details>

Co-Authored-By: Claude Code <noreply@anthropic.com>
```

### 3. PR Template
Structured PR descriptions with:
- Summary
- Test plan
- Checklist

### 4. Never Merge via Agent
```markdown
Merging is a human action
```

## Performance

### 1. Lazy Loading
Skills loaded on demand, not upfront

### 2. Bounded Operations
Limits on iterations:
- Max 3 bug fix rounds
- Specific story selection criteria

### 3. Minimal Context
Agents read only what they need:
```markdown
Read only stories in `In Review`
```

## Maintainability

### 1. Version Control Everything
`.claude/` directory in git

### 2. Update Hooks Together
Hook script and config versioned together

### 3. Clear Upgrade Path
Migration docs enable future transformations

### 4. Testable Components
Each agent/skill independently testable

## Anti-Patterns Avoided

### ❌ Fabricating Data
Never invent Jira keys, status transitions, or test results

### ❌ Assuming Success
Always verify and read back changes

### ❌ Skipping Steps
Follow workflow order strictly

### ❌ Hardcoding Config
Use environment variables and rules files

### ❌ Silent Failures
Explicit error reporting with context

### ❌ Tight Coupling
Agents don't directly call each other (except orchestrator)

### ❌ Duplicate Rules
Single source of truth for each concern

## Success Metrics

✅ **Traceability**: Every action has evidence
✅ **Reproducibility**: Same inputs → same outputs
✅ **Verifiability**: All claims can be checked
✅ **Maintainability**: Clear structure and documentation
✅ **Security**: No credentials in code
✅ **Reliability**: Bounded operations, error handling
✅ **Composability**: Agents and skills are reusable
