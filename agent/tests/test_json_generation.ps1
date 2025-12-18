# ══════════════════════════════════════════════════════════════
# NERA Agent - JSON Generation Test
# ══════════════════════════════════════════════════════════════

$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$AgentRoot = Split-Path -Parent $ScriptDir
$ConfigPath = Join-Path $AgentRoot "config\config.ps1"
$LibDir = Join-Path $AgentRoot "lib"
$OutputPath = Join-Path $ScriptDir "test_output.json"

Write-Host "Loading Modules..."
if (-not (Test-Path $ConfigPath)) {
    Write-Error "Config not found at $ConfigPath"
    exit 1
}
. $ConfigPath
. (Join-Path $LibDir "collectors.ps1")

Write-Host "Collecting Data..."

# A. Collect Metrics
$cpu = Get-NeraCpuUsage
$mem = Get-NeraMemoryUsage
$power = Get-NeraPowerEstimate -CpuUsage $cpu.UsagePercent
$apps = Get-NeraApplications
$timestamp = (Get-Date).ToUniversalTime().ToString("yyyy-MM-ddTHH:mm:ssZ")

Write-Host "Constructing JSON..."

# B. Construct Payload
$payload = @{
    deviceId     = $Global:NERA_CONFIG.DEVICE_ID
    timestamp    = $timestamp
    cpu          = @{
        usagePercent = $cpu.UsagePercent
        coreCount    = $cpu.CoreCount
    }
    memory       = @{
        usagePercent = $mem.UsagePercent
        usedMb       = $mem.UsedMb
        totalMb      = $mem.TotalMb
    }
    power        = @{
        estimatedWatts = $power
    }
    applications = $apps
}

$payloadJson = $payload | ConvertTo-Json -Depth 4

# Write to file
$payloadJson | Set-Content -Path $OutputPath

Write-Host "SUCCESS: JSON Generated successfully!"
Write-Host "Output saved to: $OutputPath"
Write-Host "`nPreview:"
Write-Host "---------------------------------------------------"
$payloadJson
Write-Host "---------------------------------------------------"
