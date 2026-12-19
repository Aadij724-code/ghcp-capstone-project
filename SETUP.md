# Setup Guide

## 1. Environment Variables

### Create .env file
```bash
cp .env.example .env
```

### Edit .env with your tokens
```bash
# .env file
ATLASSIAN_EMAIL=your-actual-email@example.com
ATLASSIAN_API_TOKEN=your-actual-atlassian-token
GITHUB_PERSONAL_ACCESS_TOKEN=your-actual-github-token
```

### How to get tokens:

**Atlassian API Token:**
1. Go to https://id.atlassian.com/manage-profile/security/api-tokens
2. Click "Create API token"
3. Copy and paste into .env

**GitHub Personal Access Token:**
1. Go to https://github.com/settings/tokens
2. Generate new token (classic)
3. Select scopes: `repo`, `read:org`, `workflow`
4. Copy and paste into .env

## 2. Load Environment

Claude Code will automatically load `.env` file when it starts.

**To verify variables are loaded:**
```bash
echo $ATLASSIAN_EMAIL
echo $ATLASSIAN_API_TOKEN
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
