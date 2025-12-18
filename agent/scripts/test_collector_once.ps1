# One-shot test of the main collector logic (without infinite loop)
$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$AgentRoot = Split-Path -Parent $ScriptDir
$ConfigPath = Join-Path $AgentRoot "config\config.ps1"
$LibDir = Join-Path $AgentRoot "lib"
$DataDir = Join-Path $AgentRoot "data"

# 1. Load Config & Libs
Write-Host "Loading Modules..."
. $ConfigPath
. (Join-Path $LibDir "collectors.ps1")

# Ensure Data Dirs
if (-not (Test-Path $DataDir)) { New-Item -ItemType Directory -Path $DataDir | Out-Null }

Write-Host "Collecting Data..."

# A. Collect Metrics
$cpu = Get-NeraCpuUsage
$mem = Get-NeraMemoryUsage
$power = Get-NeraPowerEstimate -CpuUsage $cpu.UsagePercent
$apps = Get-NeraApplications
$timestamp = (Get-Date).ToUniversalTime().ToString("yyyy-MM-ddTHH:mm:ssZ")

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

# Output to file
$outputFile = Join-Path $DataDir "last_payload.json"
$payloadJson | Set-Content -Path $outputFile

Write-Host "`n--- COLLECTED DATA ---"
Write-Host "CPU: $($cpu.UsagePercent)%"
Write-Host "Memory: $($mem.UsedMb)MB / $($mem.TotalMb)MB ($($mem.UsagePercent)%)"
Write-Host "Power: ${power}W"
Write-Host "Apps Found: $($apps.Count)"
Write-Host "`nApps with non-zero CPU:"
$apps | Where-Object { $_.cpuPercent -gt 0 } | ForEach-Object {
    Write-Host "  $($_.name): $($_.cpuPercent)% CPU, $($_.windowCount) windows"
}
Write-Host "`nOutput saved to: $outputFile"
