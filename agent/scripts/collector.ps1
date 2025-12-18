# ══════════════════════════════════════════════════════════════
# NERA Agent - Windows Connector Script
# ══════════════════════════════════════════════════════════════

$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$AgentRoot = Split-Path -Parent $ScriptDir
$ConfigPath = Join-Path $AgentRoot "config\config.ps1"
$LibDir = Join-Path $AgentRoot "lib"
$DataDir = Join-Path $AgentRoot "data"
$PendingDir = Join-Path $DataDir "pending"

# 1. Load Config & Libs
if (-not (Test-Path $ConfigPath)) {
    Write-Error "Critical: Config file lost at $ConfigPath"
    exit 1
}
. $ConfigPath
. (Join-Path $LibDir "collectors.ps1")
. (Join-Path $LibDir "network.ps1")

# Ensure Data Dirs
if (-not (Test-Path $DataDir)) { New-Item -ItemType Directory -Path $DataDir | Out-Null }
if (-not (Test-Path $PendingDir)) { New-Item -ItemType Directory -Path $PendingDir | Out-Null }

Write-Host "🌱 NERA Agent Started (Windows Background)"
Write-Host "Device: $($Global:NERA_CONFIG.DEVICE_ID)"
Write-Host "Target: $($Global:NERA_CONFIG.API_URL)"
Write-Host "Interval: $($Global:NERA_CONFIG.COLLECT_INTERVAL)s"

# 2. Main Execution Loop
while ($true) {
    try {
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
        $payloadFile = Join-Path $DataDir "last_payload.json"
        $payloadJson | Set-Content -Path $payloadFile

        Write-Host "[$(Get-Date)] Generated payload: CPU=$($cpu.UsagePercent)% RAM=$($mem.UsedMb)MB"

        # C. Send
        $sent = Send-NeraPayload -PayloadFile $payloadFile `
            -Url $Global:NERA_CONFIG.API_URL `
            -ApiKey $Global:NERA_CONFIG.API_KEY `
            -DeviceId $Global:NERA_CONFIG.DEVICE_ID

        if (-not $sent) {
            $timestampFileName = (Get-Date -Format "yyyyMMdd-HHmmss")
            $backupFile = Join-Path $PendingDir "payload_$timestampFileName.json"
            Move-Item -Path $payloadFile -Destination $backupFile -Force
            Write-Host "[$(Get-Date)] Saved to retry queue: $backupFile"
        }
    }
    catch {
        Write-Error "Error in main loop: $_"
    }

    # Wait for interval
    Start-Sleep -Seconds $Global:NERA_CONFIG.COLLECT_INTERVAL
}
