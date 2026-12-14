# Development workflow

## Business requirements and Jira

The [Pet-store Confluence Requirements page](https://epam-team-aadi.atlassian.net/wiki/spaces/Petstore/pages/2621687/Requirements.md) is the authoritative business requirements source. `docs/business-requirements.md` is only a pointer. Before implementation, QA, review, or story authoring, read the current Confluence page and the linked Jira story through the authenticated Atlassian MCP. Do not use a stale repository copy or switch sites if MCP access is unavailable.

When requirements change in Confluence, run the Pet Store Business Analyst before merging the requirement change. The agent compares affected requirement IDs with KAN stories and reconciles existing coverage or creates missing Stories only as authorized. It uses project-valid priority and severity settings and reports unresolved fields or assumptions. For Confluence edits, read the current full page, check space guidance and the HTML format guide, update with the latest snapshot token, and verify the resulting page.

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

- The checked-in `pr-tests.yml` workflow runs Maven verification and the API smoke script only for pull requests targeting `main` whose source branch is `develop`. It does not run on a schedule, validate PRs targeting `develop`, or verify Jira/Confluence story traceability.
- Repository administrators must configure branch protection to require the validation checks and approving review before merge.
