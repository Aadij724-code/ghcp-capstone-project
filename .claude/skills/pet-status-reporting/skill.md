---
name: pet-status-reporting
description: One-line status format and status board so the chat always shows the latest agent activity.
---

# Status reporting

## Agent status line

The first line of every agent reply (and of every orchestrator update):

```
STATUS | step <n>/8 | <ROLE> | <KAN-key> | <Jira status before> -> <Jira status now> | <result: ok / blocked / failed> | next: <next step>
```

Example: `STATUS | step 3/8 | DEV | KAN-5 | In Progress -> In Review | ok | next: BA docs sync`

## Orchestrator

- Before delegating, tell the user in one sentence which agent is starting which step.
- After every step, print the status line plus a board of the active story:

| Story | Priority | Jira status | Assignee | ETA | Branch / PR | Tests | Bugs |
| --- | --- | --- | --- | --- | --- | --- | --- |

- Record each step with the State Tracker so `state/delivery-state.md` always matches the chat.
- Never print a Jira status that was not read back from Jira; mark unread values `unverified`.
