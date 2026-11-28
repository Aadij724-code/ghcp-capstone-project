# Pet Store project instructions

- Treat `docs/business-requirements.md` and the linked Jira story as the source of truth.
- Keep API changes small, validated, documented, and covered by focused automated tests.
- Use Java 21 and Maven. Keep local development reproducible without external services.
- Never commit credentials, secrets, or real personal data.
- Work on a personal branch created from `develop`. Do not commit or push directly to `main` or `develop`; submit pull requests instead.
- A deployment change targets `main` from `develop`. The repository's branch protection is authoritative; local Git hooks are an additional safeguard, not a replacement.
- Do not merge a pull request or resolve a Jira story until the required review and QA evidence are recorded.
- Report command failures and unavailable integrations explicitly; do not claim remote Jira or GitHub actions succeeded unless verified.
