# TODO Tracker CLI – UX Design Document

## Overview
A developer-focused CLI tool for discovering, organizing, and acting on TODO comments scattered across a codebase. Designed for teams that want visibility into work-in-progress items without centralizing them (comments stay with code). Emphasizes discoverability, quick filtering, and seamless integration into existing workflows (pre-commit hooks, CI, local development loops).

---

## Core UX Principles

### 1. **Discoverability First**
- Commands follow familiar verb-noun patterns (`todo list`, `todo find`), not abbreviations.
- Help is contextual: `todo --help`, `todo list --help`, and inline hints when no matches are found.
- Default behaviors (like listing all TODOs) work without flags; flags refine, not gate access.

### 2. **Output as Action**
- Results are not just informative—they're actionable. Each TODO shows file path + line number so it jumps directly in editors.
- JSON output mode (`--json`) for scripting and tool integration; human-readable table is default.
- Quiet mode (`-q`) for shell scripting and hooks; verbose mode (`-v`) shows context (code snippet, assignee, due date).

### 3. **Workflow Integration**
- Designed to live in git hooks (detect new TODOs before commit), CI pipelines (block risky priorities), and developer shells.
- Respects `.gitignore` and `.todoignore` files so infrastructure TODOs don't clutter developer views.
- Supports team conventions: TODO, FIXME, HACK, XXX, NOTE, WARN patterns.

### 4. **Progressive Disclosure**
- Lightweight scanning by default; deep analysis (like showing who added each TODO) via flags.
- Grouped output reduces cognitive load; developers see structure, not flat lists.

---

## Command Structure

### Primary Commands

#### `todo list` (or `todo ls`)
List all TODOs in the codebase. Default: human-readable table, grouped by file.

```bash
# Simple: show all TODOs
todo list

# Filter by priority (high/medium/low inferred from FIXME, TODO, NOTE)
todo list --priority high

# Show only unassigned TODOs (heuristic: "TODO by Alice" vs bare "TODO")
todo list --unassigned

# Group by file; limit output
todo list --by-file | head -20

# Output as JSON for piping to other tools
todo list --json | jq '.[] | select(.priority == "high")'

# Quiet mode: just file:line, no formatting
todo list -q
```

#### `todo find <pattern>`
Search TODOs by content keyword or regex.

```bash
# Find TODOs mentioning "API" or "migration"
todo find "API"

# Use regex for complex patterns
todo find "TODO.*test" --regex

# Combine with filters
todo find "refactor" --priority high --assigned-to @alice
```

#### `todo add <message>`
Create a new TODO at cursor (for TUI/IDE plugin), or as new file entry in bulk operations. Primarily useful for scripts/CI.

```bash
todo add "Optimize database query in login flow"
```

#### `todo check <file> [--line <line-number>]`
Deep inspection of a specific TODO (context, history, related issues).

```bash
# Show full context for a TODO
todo check src/main/java/PetController.java --line 42

# Returns: TODO text, surrounding code (5-10 lines), when added, any linked Jira issues
```

---

## Output Formats

### Default (Human-Readable Table)
```
FILE                           LINE    PRIORITY    TEXT                              ASSIGNED TO
─────────────────────────────────────────────────────────────────────────────────────────────────
backend/PetController.java     42      HIGH        Refactor error handling           @alice
backend/PetController.java     88      MEDIUM      Add validation for empty names   
backend/service/PetService.java 15     LOW         Deprecate old API                @bob
```

### Tree View (grouped by file, then priority)
```
backend/
  PetController.java
    HIGH     [42]  Refactor error handling (@alice)
    MEDIUM   [88]  Add validation for empty names
  PetService.java
    LOW      [15]  Deprecate old API (@bob)
```

### JSON (for CI/tooling)
```json
[
  {
    "file": "backend/PetController.java",
    "line": 42,
    "type": "FIXME",
    "priority": "high",
    "text": "Refactor error handling",
    "assignedTo": "alice",
    "dueDate": null,
    "context": "if (pet == null) {\n  // FIXME: Refactor error handling\n  throw new...\n}"
  }
]
```

---

## Common Workflows

### Scenario 1: Pre-commit Hook
Block commits if new HIGH priority TODOs are added.

```bash
# In .githooks/pre-commit
NEW_TODOS=$(git diff --cached -U0 | todo scan --from-stdin --added-only --priority high)
if [ -n "$NEW_TODOS" ]; then
  echo "ERROR: Cannot commit with new high-priority TODOs:"
  echo "$NEW_TODOS"
  exit 1
fi
```

### Scenario 2: Sprint Planning
Export all unassigned TODOs as Jira stories (manual review first).

```bash
todo list --unassigned --format json | \
  jq '.[] | {title: .text, file: .file, priority: .priority}' | \
  jira bulk-create --project BACKLOG
```

### Scenario 3: Local Development
Show only TODOs in files you've modified today.

```bash
git diff main --name-only | \
  xargs -I {} todo check {} | \
  todo list --from-stdin --by-priority
```

---

## First-Time Setup

### Installation & Config
```bash
npm install -g @devtools/todo-tracker
# or
todo init  # Scaffolds .todorc with sensible defaults
```

### `.todorc` File
```yaml
patterns:
  - TODO
  - FIXME
  - HACK
  - XXX

ignorePaths:
  - node_modules
  - build
  - .git
  - vendor

defaultFilters:
  priority: null  # Show all by default
  groupBy: file   # Organize by file

assigneeHeuristics:
  - "{TODO by NAME}"  # Matches "TODO by Alice"
  - "{TODO @NAME}"    # Matches "TODO @alice"
```

### First Run
```bash
$ todo list
No configuration found. Run 'todo init' to scaffold .todorc.
```

After `todo init`:
```bash
$ todo list
Scanning 342 files...
Found 23 TODOs:

FILE                              LINE    PRIORITY    TEXT
─────────────────────────────────────────────────────────
backend/PetController.java        42      HIGH        Refactor error handling
...
```

---

## Success Metrics

- **Adoption**: Tool is used in pre-commit hooks or CI pipelines within first sprint.
- **Discoverability**: Developers can figure out commands with `--help` alone.
- **Integration**: Zero friction to pipe output to Jira, Slack, or logs.
- **Noise**: Developers can customize patterns and ignore paths; default config doesn't overwhelm with false positives.

---

## Future Enhancements

- **TUI mode**: `todo tui` for interactive browsing, filtering, and marking complete.
- **Slack notifications**: Daily digest of high-priority TODOs.
- **IDE plugins**: Syntax highlighting + inline "Create TODO" commands.
- **Analytics**: Track TODO lifecycle (created → resolved → avg time to close).
