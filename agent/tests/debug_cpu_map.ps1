# Debug to verify cpuMap population
$cores = (Get-CimInstance Win32_Processor).NumberOfLogicalProcessors
Write-Output "CPU Cores: $cores"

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
            $cpuMap[$r2.IDProcess] = $usageTotal
        }
    }
}

Write-Output "cpuMap has $($cpuMap.Count) entries"

# Now check specific PIDs from Get-Process
$chrome = Get-Process chrome -ErrorAction SilentlyContinue
if ($chrome) {
    Write-Output "Checking Chrome PIDs..."
    foreach ($p in $chrome | Select-Object -First 5) {
        $pid = $p.Id
        if ($cpuMap.ContainsKey($pid)) {
            Write-Output "  PID $pid -> CPU: $($cpuMap[$pid])%"
        } else {
            Write-Output "  PID $pid -> NOT FOUND in cpuMap"
        }
    }
}

# Show first 5 entries of cpuMap for reference
Write-Output "`nSample cpuMap entries:"
$cpuMap.GetEnumerator() | Select-Object -First 5 | ForEach-Object {
    Write-Output "  PID $($_.Key) -> $([math]::Round($_.Value, 2))%"
}
