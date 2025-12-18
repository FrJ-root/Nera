# Debug CPU Raw Delta Calculation
$cores = (Get-CimInstance Win32_Processor).NumberOfLogicalProcessors
Write-Output "CPU Cores: $cores"

# Snapshot 1
$raw1 = Get-CimInstance Win32_PerfRawData_PerfProc_Process | Where-Object { $_.Name -like "chrome*" } | Select-Object Name, IDProcess, PercentProcessorTime, Timestamp_Sys100NS

Write-Output "--- Snapshot 1 ---"
$raw1 | Format-Table Name, IDProcess, PercentProcessorTime, Timestamp_Sys100NS

Start-Sleep -Seconds 1

# Snapshot 2
$raw2 = Get-CimInstance Win32_PerfRawData_PerfProc_Process | Where-Object { $_.Name -like "chrome*" } | Select-Object Name, IDProcess, PercentProcessorTime, Timestamp_Sys100NS

Write-Output "--- Snapshot 2 ---"
$raw2 | Format-Table Name, IDProcess, PercentProcessorTime, Timestamp_Sys100NS

# Calculate Delta for first process
if ($raw1.Count -gt 0 -and $raw2.Count -gt 0) {
    $r1 = $raw1[0]
    $r2 = $raw2 | Where-Object { $_.IDProcess -eq $r1.IDProcess } | Select-Object -First 1
    
    if ($r2) {
        $n1 = [double]$r1.PercentProcessorTime
        $n2 = [double]$r2.PercentProcessorTime
        $d1 = [double]$r1.Timestamp_Sys100NS
        $d2 = [double]$r2.Timestamp_Sys100NS
        
        Write-Output "--- Delta Calculation for PID $($r1.IDProcess) ---"
        Write-Output "N1 (PercentProcessorTime): $n1"
        Write-Output "N2 (PercentProcessorTime): $n2"
        Write-Output "D1 (Timestamp): $d1"
        Write-Output "D2 (Timestamp): $d2"
        Write-Output "Delta N: $($n2 - $n1)"
        Write-Output "Delta D: $($d2 - $d1)"
        
        if ($d2 -gt $d1) {
            $usage = (($n2 - $n1) / ($d2 - $d1)) * 100
            Write-Output "Raw Usage (before core division): $usage"
            $usagePerCore = $usage / $cores
            Write-Output "Usage (per core adjustment): $usagePerCore"
        }
    }
}
