# Pet Store project instructions

- Treat `docs/business-requirements.md` and the linked Jira story as the source of truth.
- Keep API changes small, validated, documented, and covered by focused automated tests.
- Use Java 21 and Maven. Keep local development reproducible without external services.
- Never commit credentials, secrets, or real personal data.
- Use the Pet Store Business Analyst whenever business requirements are added or changed; reconcile the change with Jira before merging the BRD change.
- Work on a personal branch created from the latest `develop`. Do not commit or push directly to `main` or `develop`; submit pull requests to `develop`.
- Follow the Jira lifecycle in the delivery workflow skill: select ready stories by priority, create a child implementation task, record actual work, and hand off pushed PRs for review.
- QA begins only from `QA Review`; record acceptance-criteria evidence and use the project's actual pass/fail statuses.
- Review each PR using both the local diff and the GitHub browser view. The repository's required-review and branch-protection settings must be configured in GitHub; workflow files cannot enforce human approval by themselves.
- A deployment change targets `main` from `develop`. The repository's branch protection is authoritative; local Git hooks are an additional safeguard, not a replacement.
- Do not merge a pull request or resolve a Jira story until the required review and QA evidence are recorded.
- Report command failures and unavailable integrations explicitly; do not claim remote Jira or GitHub actions succeeded unless verified.
