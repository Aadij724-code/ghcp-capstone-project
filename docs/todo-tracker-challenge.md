# Challenge: TODO Tracking CLI — Critical Questions Before Building

## Executive Summary
A TODO tracking CLI promises to surface scattered action items across codebases, but solving this problem is far more complex than grepping for `// TODO` strings. This document raises the top 5 risks and hard questions the team must answer before committing resources.

---

## 1. The False-Positives Problem: Most TODOs Are Noise

**The Risk:** The vast majority of TODO comments in a codebase are aspirational, context-dependent, or already obsolete. A tool that surfaces 2,000 TODOs means nothing if 1,850 are irrelevant to anyone's current work.

**Hard Questions:**
- How do you distinguish between "TODO: refactor this hot function" (legitimate work) and "TODO: consider supporting X in the future" (parking lot thinking)?
- What's your false-positive tolerance? If the tool shows stale TODOs left by engineers who left the company, it creates distrust and tool abandonment.
- How do you handle TODOs in comments that are describing aspirational code *written three years ago*? Does filtering by age help?
- In a polyglot codebase (Java, TypeScript, Python, SQL), TODO patterns vary wildly. Can you parse them reliably?

**Example:** A team member adds `// TODO: handle edge case` while prototyping a feature, pushes to main by mistake, and forgets about it. Your tool surfaces it three months later as actionable. Developer clicks through, sees it's already handled differently, marks it as noise. Repeat 100 times → tool is dead.

---

## 2. Adoption Friction: Competing Against Entrenched Tools

**The Risk:** Teams already have parallel tracking systems (Jira tickets, GitHub Issues, inline PR comments, shared docs, Slack channels). Why switch to a new CLI tool?

**Hard Questions:**
- What does your tool do that `git grep "TODO"` or `Jira JQL` doesn't? Speed? Better UX? Jira integration?
- If a TODO is actionable, why isn't it already a Jira ticket? If it isn't, is it worth tracking at all?
- How do you justify asking teams to adopt *another* tool when they're already juggling Jira, GitHub, Slack, and email?
- What's the switching cost? Teams need training, buy-in from tech leads, and integration into their workflow (pre-commit hooks, CI, daily standup scripts).
- If your tool isn't the *system of record*, it's a stale secondary dashboard that people ignore.

**Example:** Your tool shows 50 TODOs. Product asks: "Which of these are on the roadmap?" Developers say: "No idea, that's in Jira." Tool provides zero additional insight.

---

## 3. The Maintenance Burden: Edge Cases Will Kill You

**The Risk:** TODO parsing and indexing is deceptively fragile. Real codebases have edge cases that break naive pattern matching.

**Hard Questions:**
- How do you handle multi-line TODO blocks, especially in languages with different comment styles?
- What about TODOs in strings, generated code, or vendored dependencies? Do you index those? Should you?
- If a developer refactors code and the TODO moves, does your index track it? If not, it's stale.
- How do you handle TODOs that reference external context (Jira keys, PR numbers, team members)? Can you validate they're still relevant?
- What breaks when a codebase scales to 500K+ lines? Does indexing become prohibitively slow?
- In CI/CD, who runs the indexer? On every commit? On a schedule? If it's optional, it goes stale. If it's on every commit, it's a performance cost.

**Example:** A TODO in a TypeScript template string uses backticks and spans 10 lines. Your regex misses it. A TODO in a SQL comment uses `--` instead of `//`. Missed. A developer adds a TODO in a docstring with specific Python semantics. Missed again.

---

## 4. Scope Creep: The Feature Spiral

**The Risk:** Once you launch basic TODO tracking, stakeholders will demand: priorities, assignees, due dates, notifications, Slack integration, Jira sync, burndown charts, and email digests. Each feature is a maintenance tax.

**Hard Questions:**
- How do you prevent this from becoming "Jira lite"? What's your *non-negotiable scope*?
- If you add Jira integration, who maintains it when Jira's API changes?
- If you add notifications, whose inbox gets spammed? How do you prevent alert fatigue?
- If you support priorities, how are they set? By comments? By automation? If manual, adoption breaks down.
- Do you support team-level rules (e.g., "ignore TODOs older than 90 days in legacy modules")? This is configuration debt.

**Example:** MVP launches with 20 TODOs. CTO asks for per-team dashboards. Marketing asks for a burndown chart. QA asks for "pending fix TODOs" highlighting. Each request adds complexity; none of it moves the needle if the problem was never well-defined.

---

## 5. The Real Problem Isn't Named: What Are We Actually Solving?

**The Risk:** The team may not have articulated the actual problem. "We have TODOs scattered across the codebase" is a symptom, not a problem.

**Hard Questions:**
- **What's the top pain point this tool solves?**
  - Are engineers forgetting to do important work? (If so, the problem is project management, not discoverability.)
  - Are code reviewers missing TODOs that should block merges? (If so, the problem is code review process, not a tracking tool.)
  - Are TODOs being duplicated across the codebase? (If so, refactor the codebase instead.)
  - Are tech leads unable to prioritize refactoring work? (If so, the problem is a backlog, not scattered TODOs.)

- **What metric does success look like?**
  - Fewer stale TODOs? (Measure baseline first.)
  - Faster identification of tech debt? (By how much? For whom?)
  - Higher code quality? (Needs a proxy metric.)

- **Who is the user?** A solo developer? A tech lead? A QA team? Each has different needs.

**Example:** After 3 months of building, you discover the real problem was that sprint planning didn't account for tech debt. TODOs were just a symptom of poor backlog management. Your tool doesn't solve that.

---

## Recommended Next Steps

Before writing code, do this:

1. **User research:** Interview 5–10 developers on the target team. Ask: "How do you currently track technical debt?" and "What would change if you had a TODO CLI?"
2. **Baseline measurement:** Actually count and categorize TODOs in your codebase. What percentage are stale? Actionable? Jira-duplicate?
3. **MVP scope lock:** Agree on a hard list of *out of scope* features (Jira sync, notifications, priorities, etc.) to prevent scope creep.
4. **Success criteria:** Define one or two concrete metrics (e.g., "tech lead can identify all TODOs blocking a module in <10 seconds" or "stale TODO count drops 30% in 6 weeks").
5. **Comparison matrix:** Create a one-pager: "TODO CLI vs. Jira + grep + team discipline." Why is each row worth the switching cost?

---

## Bottom Line

This idea may be valuable—but only if it solves a *real, specific problem* that people currently care about enough to adopt it. Right now, it's a tool in search of a problem. Answer the hard questions first.
