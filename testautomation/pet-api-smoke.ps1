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
    $createdPet = $created.Body | ConvertFrom-Json
    Write-Output "PASS: create pet"

    $catalog = Invoke-PetApi -Method "GET" -Path "/api/pets"
    Assert-Status -Response $catalog -Expected 200
    $listedPet = @($catalog.Body | ConvertFrom-Json) |
        Where-Object { $_.id -eq $createdPet.id }
    if (-not $listedPet) {
        throw "Created pet was not present in the catalog response."
    }
    Write-Output "PASS: list catalog includes created pet"
} finally {
    $client.Dispose()
}
