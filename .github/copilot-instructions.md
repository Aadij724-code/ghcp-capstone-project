# Pet Store project instructions

- Treat the Pet-store Confluence Requirements page and the linked Jira story as the product source of truth. The local `docs/business-requirements.md` is only a pointer and must not be used as a fallback specification.
- Before requirements or implementation work, read the current Confluence Requirements, Architecture, and Implementation-plan pages through the authenticated Atlassian MCP. Use the site and page URLs in the local-only instructions. If MCP access is unavailable, stop and report the blocker rather than relying on stale repository copies or another site.
- For Confluence edits, read the current page and space guidance first, follow the HTML format guide, and use the returned snapshot token for the update. Never put Atlassian credentials or tokens in repository files.
- Keep API changes small, validated, documented, and covered by focused automated tests.
- Use Java 21 and Maven. Keep local development reproducible without external services.
- Never commit credentials, secrets, or real personal data.
- Use the Pet Store Business Analyst whenever a business requirement is added or changed in Confluence; reconcile the change with existing Jira stories before merging the requirement change.
- Work on a personal branch created from the latest `develop`. Do not commit or push directly to `main` or `develop`; submit pull requests to `develop`.
- Follow the serial Jira lifecycle in the `pet-store-delivery-workflow` skill: select ready stories by priority, move to `In Progress`, set assignee and ETA, record actual work, mark `In Review` when DEV is complete, and hand off to QA.
- QA begins only from `In Review`; record acceptance-criteria evidence, pass to `Done`, or fail to `Failed by QA` with a linked bug.
- Review each PR using both the local diff and the GitHub browser view. The repository's required-review and branch-protection settings must be configured in GitHub; workflow files cannot enforce human approval by themselves.
- A deployment change targets `main` from `develop`. The repository's branch protection is authoritative; local Git hooks are an additional safeguard, not a replacement.
- Do not merge a pull request or resolve a Jira story until the required review and QA evidence are recorded.
- Report command failures and unavailable integrations explicitly; do not claim remote Jira or GitHub actions succeeded unless verified.
