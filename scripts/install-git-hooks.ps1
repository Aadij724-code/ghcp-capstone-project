$ErrorActionPreference = "Stop"

git rev-parse --show-toplevel | Out-Null
if ($LASTEXITCODE -ne 0) {
    throw "Run this script from inside the cloned Git repository."
}

git config --local core.hooksPath .githooks
if ($LASTEXITCODE -ne 0) {
    throw "Could not configure the repository-local Git hooks path."
}

Write-Output "Repository-local hooks are enabled from .githooks."
