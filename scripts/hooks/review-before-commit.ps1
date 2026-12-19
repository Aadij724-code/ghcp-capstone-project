# Copilot preToolUse hook: reviews staged changes before an agent runs `git commit`.
# Reads the tool-call JSON on stdin; prints a deny decision if any check fails.
$ErrorActionPreference = "Stop"
$raw = [Console]::In.ReadToEnd()
if (-not $raw) { exit 0 }

try { $event = $raw | ConvertFrom-Json } catch { exit 0 }
$toolArgs = $event.toolArgs
if ($toolArgs -is [string]) { try { $toolArgs = $toolArgs | ConvertFrom-Json } catch { } }
$command = "$($toolArgs.command)"
if ($command -notmatch '\bgit\s+(-[^\s]+\s+)*commit\b') { exit 0 }

$problems = New-Object System.Collections.Generic.List[string]

$branch = (git symbolic-ref --quiet --short HEAD 2>$null)
if ($branch -in @("main", "develop")) {
    $problems.Add("Commits to '$branch' are blocked; use a personal branch.")
}

$staged = @(git diff --cached --name-only --diff-filter=d)
if ($staged.Count -eq 0 -and $command -notmatch '\s-a') {
    $problems.Add("Nothing is staged; stage the intended files first.")
}

$buildFiles = $staged | Where-Object { $_ -match '(^|/)(target|node_modules)/|(^|/)\.env$|\.playwright-mcp/' }
if ($buildFiles) { $problems.Add("Build output, .env, or Playwright artifacts staged: $($buildFiles -join ', ')") }

$secretPattern = '(?i)(ATATT[A-Za-z0-9]{20,}|ghp_[A-Za-z0-9]{30,}|AKIA[0-9A-Z]{16})'
$added = git diff --cached -U0 | Where-Object { $_ -match '^\+[^+]' }
$suspicious = $added | Where-Object { $_ -match $secretPattern } | Where-Object {
    # Exclude documentation examples and environment variable placeholders
    $_ -notmatch '\$\{env:|your-|example\.|placeholder' -and
    $_ -notmatch '(API_TOKEN|PERSONAL_ACCESS_TOKEN)["'']?\s*[:=]\s*["'']?\$\{env:' -and
    $_ -notmatch '(API_TOKEN|PERSONAL_ACCESS_TOKEN)=your-'
}
if ($suspicious) {
    $problems.Add("Possible secret in staged changes.")
}

$backendChanged = $staged | Where-Object { $_ -match '^backend/' }
if ($backendChanged -and $problems.Count -eq 0) {
    Push-Location backend
    $ErrorActionPreference = "Continue"
    $out = mvn -B -q test 2>&1
    $code = $LASTEXITCODE
    $ErrorActionPreference = "Stop"
    Pop-Location
    if ($code -ne 0) {
        $problems.Add("mvn test failed: " + (($out | Select-Object -Last 15) -join " | "))
    }
}

if ($problems.Count -gt 0) {
    $reason = "Pre-commit review failed: " + ($problems -join " ")
    @{ permissionDecision = "deny"; permissionDecisionReason = $reason } | ConvertTo-Json -Compress
}
exit 0
