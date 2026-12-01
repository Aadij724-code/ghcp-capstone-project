# Development workflow

## Business requirements and Jira

When `docs/business-requirements.md` is added or changed, run the Pet Store Business Analyst before merging the change. The agent compares the affected requirement IDs with Jira, updates existing coverage or creates missing Stories, sets the project-valid priority, sets severity only when configured for Stories, and reports any unresolved field or status.

The `Requirements story traceability` GitHub Action checks BRD-changing pull requests for a Jira issue key in the PR description. It does not invoke the Copilot BA agent or verify Jira records; run the agent and confirm the issues before adding the keys.

## Implementation and review

1. Install the local branch-protection hooks:

   ```powershell
   powershell -ExecutionPolicy Bypass -File scripts/install-git-hooks.ps1
   ```

2. The Developer selects the highest-priority unblocked Story, transitions it to the configured active status, creates an implementation sub-task, and logs actual time against that sub-task.
3. Implement on a personal branch based on the latest `develop`. Run tests, commit, push, and open a PR targeting `develop`.
4. The Senior Reviewer checks both the local diff against `develop` and the same PR in the GitHub browser. A review is incomplete if either view cannot be verified.
5. Do not merge until the required review and QA evidence are recorded.

The Git hooks are local safeguards and must be installed per clone. GitHub branch protection and required approving reviews must also be configured in repository settings; a workflow file cannot enforce human approval by itself.

## QA

QA starts when a Story reaches `QA Review`. Run the Maven tests and API smoke automation, add repeatable synthetic-data automation where needed, and record exact evidence against the acceptance criteria. Move a passing Story to the configured completed state only after all criteria pass. Move a failing Story to the configured `Failed` state and include reproducible evidence; if that status is unavailable, report the workflow limitation without guessing a substitute.

## GitHub Actions

- `Pet API validation` runs Maven verification and the API smoke script for backend or automation changes pushed to `develop`, for matching PRs targeting `develop`, and daily at 07:00 India Standard Time (01:30 UTC). The scheduled run checks out `develop`; GitHub schedules execute only after the workflow exists on the default branch.
- `Requirements story traceability` runs for PRs targeting `develop` that change the BRD and requires Jira issue keys in the PR description.
- Repository administrators must configure branch protection to require the validation checks and approving review before merge.
