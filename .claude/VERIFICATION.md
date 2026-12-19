# Claude Code Migration Verification Checklist

## Pre-Flight Checks

### 1. Environment Variables
Ensure these are set in your environment:
```bash
# Check if variables are set
echo $ATLASSIAN_EMAIL
echo $ATLASSIAN_API_TOKEN  
echo $GITHUB_PERSONAL_ACCESS_TOKEN
```

### 2. MCP Server Connectivity
Test MCP servers are accessible:
- [ ] Atlassian MCP can connect to Jira
- [ ] Atlassian MCP can connect to Confluence
- [ ] Playwright MCP is available
- [ ] GitHub MCP can access repository

### 3. File Structure
Verify directory structure:
```bash
# Should show 6 agent files
ls .claude/agents/*.md | wc -l

# Should show 11 skill directories
ls -d .claude/skills/*/ | wc -l

# Should show 2 rule files
ls .claude/rules/*.md | wc -l
```

## Agent Verification

Test each agent can be invoked:

### Orchestrator Agent
```
"Load the Pet Store Serial Orchestrator agent"
```
Expected: Agent loads and understands its role

### Business Analyst Agent  
```
"Load the Pet Store Business Analyst agent"
```
Expected: Agent loads and can read Jira context

### Developer Agent
```
"Load the Pet Store Developer agent"
```
Expected: Agent loads and understands development workflow

### QA Agent
```
"Load the Pet Store QA agent"
```
Expected: Agent loads and understands testing tools

### State Tracker Agent
```
"Load the Pet Store State Tracker agent"
```
Expected: Agent loads and can read/write state ledger

## Skill Verification

Test skills can be loaded:

### Core Workflow Skills
- [ ] `pet-store-delivery-workflow` - Serial workflow definition
- [ ] `pet-status-reporting` - Status formatting
- [ ] `run-sdlc` - Main entry point

### Context Skills  
- [ ] `pet-confluence-context` - Confluence reading
- [ ] `pet-jira-context` - Jira reading
- [ ] `pet-jira-practices` - Jira hygiene

### Domain Skills
- [ ] `pet-story-authoring` - Story creation
- [ ] `pet-docs-sync` - Documentation sync
- [ ] `pet-api-testing` - Testing procedures
- [ ] `pet-bug-reporting` - Bug workflow
- [ ] `spring-boot-rest-development` - Java/Spring conventions

## Integration Tests

### Test 1: MCP Connectivity
```
"Can you read the KAN project from Jira?"
```
Expected: Returns list of stories or confirms access

### Test 2: Skill Loading
```
"Load the pet-store-delivery-workflow skill"
```
Expected: Skill loads and shows workflow steps

### Test 3: State Ledger
```
"Read the state/delivery-state.md file"
```
Expected: Shows current delivery state

### Test 4: Agent Delegation (Orchestrator)
```
"Which story is next?"
```
Expected: 
- Orchestrator loads
- Calls Business Analyst
- Returns prioritized story list
- Shows status board

## Full Workflow Test

### End-to-End SDLC
```
/run-sdlc
```

Expected sequence:
1. ✅ State Tracker checks current state
2. ✅ BA reads Confluence + Jira, grooms stories
3. ✅ Orchestrator selects highest-priority story
4. ✅ DEV implements, tests, pushes branch, creates PR
5. ✅ BA syncs Confluence documentation
6. ✅ QA tests with multiple tools
7. ✅ QA passes or fails with bug
8. ✅ (If bug) DEV fixes, QA retests
9. ✅ BA final docs sync
10. ✅ Orchestrator conclusion report

## Hook Verification

### Pre-Commit Hook
```bash
# Try committing to main (should block)
git checkout main
git commit --allow-empty -m "test"
```
Expected: Hook blocks commits to main/develop

```bash
# Try committing with nothing staged (should block)
git checkout -b test-hook
git commit -m "test"
```
Expected: Hook blocks empty commits

## Troubleshooting

### Skills Not Loading
- Check file names are lowercase: `skill.md` not `SKILL.md`
- Verify frontmatter has `name:` field
- Restart Claude Code session

### MCP Connection Failures
- Verify environment variables are set
- Check `.vscode/mcp.json` syntax
- Test MCP server manually: `npx @modelcontextprotocol/server-atlassian`

### Agent Not Found
- Check `.claude/agents/` directory exists
- Verify agent files have `.md` extension (not `.agent.md`)
- Check agent frontmatter has `name:` and `description:`

### Path References Wrong
- Search for `.github` references: `grep -r "\.github" .claude/`
- Should only find references to preserved files (workflows, PR template)

## Success Criteria

✅ All 6 agents load successfully
✅ All 11 skills are accessible
✅ MCP servers connect (Jira, Confluence, GitHub, Playwright)
✅ Orchestrator can coordinate workflow
✅ State ledger can be read/written
✅ Hooks function correctly
✅ Full SDLC workflow completes end-to-end

## Notes

- First run may be slower as MCP servers initialize
- Some operations require actual Jira/Confluence access
- Test with a small story first before full workflow
- State ledger persists across runs in `state/delivery-state.md`
