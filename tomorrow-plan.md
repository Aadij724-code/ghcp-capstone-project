# Tomorrow Plan

## Goal

Take a small GitHub project that already has 2-3 working endpoints and use it to demonstrate a Jira/GitHub MCP workflow with BA, DEV, and QA agents.

## Tasks to complete before creating agents

1. **Prepare the sample project**
   - [ ] Select or create a small GitHub repository.
   - [ ] Confirm that the repository already contains 2-3 working endpoints.
   - [ ] Review the existing project structure, API conventions, and test setup.

2. **Create a Jira board**
   - [ ] Create or identify the project board for this exercise.
   - [ ] Add a story for implementing an additional endpoint.
   - [ ] Add enough acceptance criteria for the BA and DEV agents to understand the expected behavior.
   - [ ] Add a separate story for writing tests for the new endpoint.

3. **Create a GitHub issue**
   - [ ] Create an issue for the endpoint that is not currently working.
   - [ ] Include clear reproduction steps, expected behavior, and actual behavior.
   - [ ] Link or label the issue so it can be discovered by GitHub MCP.

4. **Connect MCP integrations**
   - [ ] Connect Jira MCP and verify that stories and board items can be read.
   - [ ] Connect GitHub MCP and verify that the repository issues can be read.
   - [ ] Confirm that the agents can access the relevant project and issue information.

5. **Create the agents**
   - [ ] Create a **BA agent** to refine stories and acceptance criteria.
   - [ ] Create a **DEV agent** to implement the endpoint and fix the GitHub issue.
   - [ ] Create a **QA agent** to add tests and validate success criteria.

## Suggested workflow

1. The BA agent reads the Jira stories and clarifies the endpoint requirements.
2. The DEV agent implements the additional endpoint and addresses the failing endpoint issue.
3. The QA agent adds endpoint tests and verifies them against the acceptance criteria.
4. Review Jira and GitHub updates after the agents complete their work.

## End-of-day expected outcome

- A Jira board contains stories for endpoint implementation and testing.
- A GitHub issue describes the endpoint that is not working.
- Jira and GitHub MCP connections can read their respective items.
- BA, DEV, and QA agents are configured and ready to work on the project.
