# TODO Tracker CLI: Technical Architecture

## Overview
A high-performance TODO tracking CLI that extracts, indexes, and queries TODO comments from source code at scale. Designed for teams managing thousands of tasks across large codebases.

## 1. Parsing Strategy

**Approach: Hybrid lexical + language-aware parsing**

- **Regex-first for speed**: Use compiled regex patterns to extract comment blocks efficiently. Supports `TODO`, `FIXME`, `HACK`, `BUG`, `XXX` with optional metadata (priority, assignee, deadline).
  - Pattern: `(TODO|FIXME|HACK|BUG|XXX)\s*(?:\[([^\]]+)\])?\s*(?:@(\w+))?\s*(?:\(([^)]+)\))?\s*:\s*(.+)`
  - Captures: type, priority, assignee, deadline, description

- **Language-specific plugins** (pluggable): For languages with multi-line comment conventions (Python docstrings, JSDoc), use minimal AST parsing via tree-sitter to handle nested/block comments accurately without false positives.

- **Comment extraction by extension**: Map file extensions to comment patterns (`.py` → `#`, `.java` → `//` and `/**/`, etc.). Skip binary files and common directories (`.git`, `node_modules`, `target`).

**Trade-off**: Regex is fast but misses context. Tree-sitter adds ~5-10% overhead but eliminates false positives in complex codebases. Solution: Use regex by default, enable tree-sitter per language via `.todorc`.

## 2. Storage and Indexing

**Approach: Tiered caching with file-system watching**

- **On-disk SQLite database** (`~/.todo-tracker/db.sqlite`):
  - Schema: `todos(id, file_path, line_num, type, priority, assignee, deadline, description, created_at, updated_at, file_hash)`
  - Indexes on: `(file_path, line_num)`, `(type, priority)`, `(assignee)`, `(deadline)`
  - File hash enables incremental updates: only re-parse files that changed

- **Incremental updates**:
  - On first run: full scan and index (~2-5 minutes for 100K files)
  - Subsequent runs: Git `--diff-index HEAD` to find modified files, re-parse only those
  - Optional file watcher (via `--watch`) for real-time updates during development

- **Cache invalidation**: Store `.gitignore` patterns and project `tsconfig.json` paths to exclude from scanning.

**Trade-off**: SQLite adds persistence but introduces write contention in teams. Solution: Use SQLite's `PRAGMA journal_mode=WAL` for concurrent reads; write serialization via file lock.

## 3. Filtering and Querying

**Approach: CLI flags + optional query language**

- **Query model**: Flat relational schema (file_path, line_num, type, priority, assignee, deadline, description)

- **CLI-first interface** (no SQL exposed):
  ```
  todo list --type=TODO --priority=HIGH --assignee=@me --due-before=2025-01-15
  todo list --file="src/**/*.ts" --grep="auth|security"
  todo export --format=csv --group-by=assignee
  ```

- **Optional Flux-like query DSL** for power users:
  ```
  from(bucket: "todos")
    | filter(fn: (r) => r.assignee == "@alice" and r.priority == "HIGH")
    | group(columns: ["file_path"])
  ```

- **Built-in grouping**: Group by assignee, priority, deadline, file, or type for team dashboards.

**Trade-off**: CLI flags are discoverable; DSL is powerful but adds complexity. Solution: CLI flags cover 95% of use cases; DSL is opt-in via `--query` flag.

## 4. Performance and Scalability

**Bottleneck analysis and mitigations**:

| Component | Bottleneck | Solution |
|-----------|-----------|----------|
| **File I/O** | Reading 100K files sequentially | Parallel file scanner (workers=CPU_count) |
| **Parsing** | Regex on large files | Lazy line-by-line parsing; skip files >10MB |
| **Indexing** | Database writes during full scan | Batch inserts (1000 rows/commit) + WAL |
| **Filtering** | Query latency on large indexes | SQLite query planner + pre-computed aggregates |

**Optimization targets**:
- **Fast path**: Re-parse only modified files (via Git) → ~100ms for typical changes
- **Full scan**: Parallel regex parsing with thread pool → ~30-60 seconds for 100K files
- **Queries**: Pre-aggregate counts by type/priority/assignee on-disk → instant leaderboards

**Memory efficiency**: Stream large files; don't load entire codebase into memory. Use SQLite to avoid in-process data structures.

## 5. Implementation Priorities

1. **Phase 1 (MVP)**: Regex parsing + SQLite indexing + CLI flags (file, type, priority filters)
2. **Phase 2**: Incremental updates via Git; file watcher support
3. **Phase 3**: Query DSL, team dashboards, CI/CD integration
4. **Phase 4**: IDE plugins (VSCode, JetBrains); real-time sync

## Conclusion

This architecture trades occasional full-scan overhead for fast incremental updates and reliable persistence. The hybrid parsing strategy (regex + optional AST) balances speed with accuracy. By deferring DSL and IDE integration to later phases, we ship a focused, fast core that solves the common case first.
