# ══════════════════════════════════════════════════════════════
# NERA Agent - Windows Network Library
# ══════════════════════════════════════════════════════════════

function Send-NeraPayload {
    param(
        [string]$PayloadFile,
        [string]$Url,
        [string]$ApiKey,
        [string]$DeviceId
    )

    if (-not (Test-Path $PayloadFile)) {
        Write-Error "Payload file not found: $PayloadFile"
        return $false
    }

    $json = Get-Content -Raw $PayloadFile

    try {
        $response = Invoke-RestMethod -Uri "$Url/api/v1/consumption/ingest" `
            -Method Post `
            -Body $json `
            -Headers @{ 
                "X-API-Key"   = $ApiKey
                "X-Device-ID" = $DeviceId
                "Content-Type"= "application/json"
            } `
            -ErrorAction Stop

        Write-Host "✅ Data sent successfully"
        return $true
    }
    catch {
        Write-Host "❌ Failed to send: $_"
        return $false
    }
}
