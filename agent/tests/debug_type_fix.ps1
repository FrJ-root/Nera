# Debug to confirm type mismatch issue
$cores = (Get-CimInstance Win32_Processor).NumberOfLogicalProcessors
$cpuMap = @{}

# Snapshot 1
$raw1 = Get-CimInstance Win32_PerfRawData_PerfProc_Process | Select-Object IDProcess, PercentProcessorTime, Timestamp_Sys100NS

Start-Sleep -Seconds 1

# Snapshot 2
$raw2 = Get-CimInstance Win32_PerfRawData_PerfProc_Process | Select-Object IDProcess, PercentProcessorTime, Timestamp_Sys100NS

# Create dictionary for lookup
$dict1 = @{}
foreach ($r in $raw1) { $dict1[$r.IDProcess] = $r }

foreach ($r2 in $raw2) {
    if ($dict1.ContainsKey($r2.IDProcess)) {
        $r1 = $dict1[$r2.IDProcess]
        
        $n2 = [double]$r2.PercentProcessorTime
        $n1 = [double]$r1.PercentProcessorTime
        $d2 = [double]$r2.Timestamp_Sys100NS
        $d1 = [double]$r1.Timestamp_Sys100NS
        
        if ($d2 -gt $d1) {
            $usage = (($n2 - $n1) / ($d2 - $d1)) * 100
            $usageTotal = $usage / $cores
            
            if ($usageTotal -lt 0) { $usageTotal = 0 }
            # FIX: Cast to Int32 for consistent key type
            $cpuMap[[int]$r2.IDProcess] = $usageTotal
        }
    }
}

Write-Output "cpuMap has $($cpuMap.Count) entries"

# Check key types
$firstKey = ($cpuMap.Keys | Select-Object -First 1)
Write-Output "First key type: $($firstKey.GetType().Name)"

# Get known apps with windows
$apps = Get-Process | Where-Object { $_.MainWindowHandle -ne 0 -and $_.MainWindowTitle.Length -gt 0 }

Write-Output "`nApps with windows and their CPU (FIXED):"
foreach ($a in $apps) {
    $procId = [int]$a.Id
    $cpuVal = 0
    if ($cpuMap.ContainsKey($procId)) {
        $cpuVal = [math]::Round($cpuMap[$procId], 2)
    }
    Write-Output "  $($a.ProcessName) (PID $procId) -> CPU: $cpuVal%"
}
