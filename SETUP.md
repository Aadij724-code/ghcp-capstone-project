# Setup Guide

## 1. Environment Variables

### Create .env file
```bash
cp .env.example .env
```

### Edit .env with your tokens
```bash
# .env file
CONFLUENCE_EMAIL=your-actual-email@example.com
CONFLUENCE_API_TOKEN=your-actual-confluence-token
CONFLUENCE_BASE_URL=https://your-org.atlassian.net
GITHUB_PERSONAL_ACCESS_TOKEN=your-actual-github-token
```

### How to get tokens:

**Confluence/Atlassian API Token:**
1. Go to https://id.atlassian.com/manage-profile/security/api-tokens
2. Click "Create API token"
3. Copy and paste into .env as CONFLUENCE_API_TOKEN

**GitHub Personal Access Token:**
1. Go to https://github.com/settings/tokens
2. Click "Generate new token" → "Generate new token (classic)"
3. **Required scopes/permissions:**
   - ✅ **repo** (Full control of private repositories)
     - Includes: repo:status, repo_deployment, public_repo, repo:invite, security_events
   - ✅ **workflow** (Update GitHub Action workflows)
   - ✅ **read:org** (Read org and team membership)
4. Set expiration (recommended: 90 days or No expiration for development)
5. Click "Generate token"
6. Copy and paste into .env as GITHUB_PERSONAL_ACCESS_TOKEN

## 2. Load Environment

Claude Code will automatically load `.env` file when it starts.

**To verify variables are loaded:**
```bash
echo $CONFLUENCE_EMAIL
echo $CONFLUENCE_API_TOKEN
echo $CONFLUENCE_BASE_URL
echo $GITHUB_PERSONAL_ACCESS_TOKEN
```

## 3. Test MCP Connection

Ask Claude:
```
"Can you read the KAN project from Jira?"
```

If this works, your MCP servers are connected correctly.

## 4. Run Workflow

```
/run-sdlc
```

Or:
```
"Which story is next?"
"Implement KAN-5"
```

## Troubleshooting

### MCP servers not connecting
- Verify .env file exists and has correct values
- Check no extra spaces around `=` in .env
- Restart Claude Code to reload environment
- Try `npx @modelcontextprotocol/server-atlassian` manually to test

### "Permission denied" errors
- Check API tokens have correct permissions
- Atlassian: Needs read/write access to Jira and Confluence
- GitHub: Needs repo access

### Environment variables not loading
- .env must be in project root (same level as .claude/)
- Use `.env` not `.env.local` or other variants
- No quotes needed around values in .env file
