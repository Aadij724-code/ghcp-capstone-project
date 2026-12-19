param(
    [string]$BaseUrl = "http://localhost:8080",
    # One or more of: list, get, create, stock, all. QA runs the check for the story under test.
    [string[]]$Check = @("all")
)

$ErrorActionPreference = "Stop"
Add-Type -AssemblyName System.Net.Http

$client = [System.Net.Http.HttpClient]::new()

function Invoke-PetApi {
    param(
        [Parameter(Mandatory = $true)][string]$Method,
        [Parameter(Mandatory = $true)][string]$Path,
        [object]$Body
    )

    $request = [System.Net.Http.HttpRequestMessage]::new(
        [System.Net.Http.HttpMethod]::new($Method),
        "$BaseUrl$Path"
    )

    if ($PSBoundParameters.ContainsKey("Body")) {
        $json = if ($Body -is [string]) { $Body } else { $Body | ConvertTo-Json -Compress }
        $request.Content = [System.Net.Http.StringContent]::new(
            $json, [System.Text.Encoding]::UTF8, "application/json")
    }

    $response = $client.SendAsync($request).GetAwaiter().GetResult()
    $content = $response.Content.ReadAsStringAsync().GetAwaiter().GetResult()
    return [pscustomobject]@{
        StatusCode = [int]$response.StatusCode
        Body       = $content
        Location   = $response.Headers.Location
    }
}

function Assert-Status {
    param($Response, [int]$Expected, [string]$Label)
    if ($Response.StatusCode -ne $Expected) {
        throw "FAIL: $Label - expected HTTP $Expected but received HTTP $($Response.StatusCode): $($Response.Body)"
    }
    Write-Output "PASS: $Label (HTTP $Expected)"
}

# BR-001 GET /api/pets
function Test-List {
    $r = Invoke-PetApi -Method GET -Path "/api/pets"
    Assert-Status $r 200 "list pets"
    if ($r.Body.TrimStart()[0] -ne '[') { throw "FAIL: list pets - body is not a JSON array: $($r.Body)" }
}

# BR-002 GET /api/pets/{id}; seeded pet 1 must exist (NFR-003)
function Test-Get {
    $r = Invoke-PetApi -Method GET -Path "/api/pets/1"
    Assert-Status $r 200 "get seeded pet by id"
    $pet = $r.Body | ConvertFrom-Json
    foreach ($field in "id", "name", "species", "breed", "quantityOnHand") {
        if ($pet.PSObject.Properties.Name -notcontains $field) { throw "FAIL: get pet - missing field '$field'" }
    }
    Assert-Status (Invoke-PetApi -Method GET -Path "/api/pets/999999") 404 "get unknown pet id"
}

# BR-003 POST /api/pets
function Test-Create {
    $suffix = [guid]::NewGuid().ToString("N").Substring(0, 8)
    $r = Invoke-PetApi -Method POST -Path "/api/pets" -Body @{
        name = "Smoke-$suffix"; species = "cat"; breed = "Test"; quantityOnHand = 2
    }
    Assert-Status $r 201 "create pet"
    if (-not $r.Location) { throw "FAIL: create pet - Location header missing" }
    $bad = Invoke-PetApi -Method POST -Path "/api/pets" -Body @{ name = " "; species = "cat"; quantityOnHand = -1 }
    Assert-Status $bad 400 "reject invalid pet"
}

# BR-004 PATCH /api/pets/{id}/stock; seeded pet 1 must exist (NFR-003)
function Test-Stock {
    $r = Invoke-PetApi -Method PATCH -Path "/api/pets/1/stock" -Body @{ quantityOnHand = 5 }
    Assert-Status $r 200 "update stock"
    if (($r.Body | ConvertFrom-Json).quantityOnHand -ne 5) { throw "FAIL: update stock - quantity not updated" }
    Assert-Status (Invoke-PetApi -Method PATCH -Path "/api/pets/1/stock" -Body @{ quantityOnHand = -1 }) 400 "reject negative stock"
    Assert-Status (Invoke-PetApi -Method PATCH -Path "/api/pets/999999/stock" -Body @{ quantityOnHand = 1 }) 404 "stock for unknown pet"
}

$checks = @{ list = ${function:Test-List}; get = ${function:Test-Get}; create = ${function:Test-Create}; stock = ${function:Test-Stock} }
$selected = if ($Check -contains "all") { $checks.Keys | Sort-Object } else { $Check }

try {
    foreach ($name in $selected) {
        if (-not $checks.ContainsKey($name)) { throw "Unknown check '$name'. Use list, get, create, stock, or all." }
        & $checks[$name]
    }
} finally {
    $client.Dispose()
}
