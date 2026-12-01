param(
    [string]$BaseUrl = "http://localhost:8080"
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
        if ($Body -is [string]) {
            $json = $Body
        } else {
            $json = $Body | ConvertTo-Json -Compress
        }

        $request.Content = [System.Net.Http.StringContent]::new(
            $json,
            [System.Text.Encoding]::UTF8,
            "application/json"
        )
    }

    $response = $client.SendAsync($request).GetAwaiter().GetResult()
    $content = $response.Content.ReadAsStringAsync().GetAwaiter().GetResult()
    return [pscustomobject]@{
        StatusCode = [int]$response.StatusCode
        Body       = $content
    }
}

function Assert-Status {
    param(
        [Parameter(Mandatory = $true)]$Response,
        [Parameter(Mandatory = $true)][int]$Expected
    )

    if ($Response.StatusCode -ne $Expected) {
        throw "Expected HTTP $Expected but received HTTP $($Response.StatusCode): $($Response.Body)"
    }
}

try {
    $suffix = [guid]::NewGuid().ToString("N").Substring(0, 8)
    $created = Invoke-PetApi -Method "POST" -Path "/api/pets" -Body @{
        name           = "Smoke-$suffix"
        species        = "cat"
        breed          = "Test"
        quantityOnHand = 2
    }
    Assert-Status -Response $created -Expected 201
    $petId = ($created.Body | ConvertFrom-Json).id
    Write-Output "PASS: create pet"

    $updated = Invoke-PetApi -Method "PATCH" -Path "/api/pets/$petId/stock" -Body @{
        quantityOnHand = 7
    }
    Assert-Status -Response $updated -Expected 200
    if (($updated.Body | ConvertFrom-Json).quantityOnHand -ne 7) {
        throw "Stock update response did not contain quantityOnHand 7."
    }
    Write-Output "PASS: update stock"

    $negativeUpdate = Invoke-PetApi -Method "PATCH" -Path "/api/pets/$petId/stock" -Body @{
        quantityOnHand = -1
    }
    Assert-Status -Response $negativeUpdate -Expected 400
    Write-Output "PASS: reject negative stock"

    $afterRejectedUpdate = Invoke-PetApi -Method "GET" -Path "/api/pets/$petId"
    Assert-Status -Response $afterRejectedUpdate -Expected 200
    if (($afterRejectedUpdate.Body | ConvertFrom-Json).quantityOnHand -ne 7) {
        throw "Rejected stock update changed the stored quantity."
    }
    Write-Output "PASS: rejected update preserves inventory"

    $missingPet = Invoke-PetApi -Method "GET" -Path "/api/pets/999999999"
    Assert-Status -Response $missingPet -Expected 404
    Write-Output "PASS: unknown pet returns 404"
} finally {
    $client.Dispose()
}
