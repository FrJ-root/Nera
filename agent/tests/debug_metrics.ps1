$chrome = Get-Process chrome -ErrorAction SilentlyContinue
Write-Host "--- Chrome Process Debug ---"
if ($chrome) {
    $chrome | Where-Object { $_.MainWindowHandle -ne 0 } | Format-Table Id, MainWindowTitle, MainWindowHandle, WorkingSet64
    Write-Host "Total Chrome Processes: $($chrome.Count)"
    Write-Host "Processes with WindowHandle != 0: $(($chrome | Where-Object { $_.MainWindowHandle -ne 0 }).Count)"
} else {
    Write-Host "Chrome not found."
}

Write-Host "`n--- CPU Counter Debug ---"
try {
    $c = Get-Counter "\Process(chrome*)\% Processor Time" -MaxSamples 1 -ErrorAction Stop
    $c.CounterSamples | Format-Table Path, InstanceName, CookedValue
} catch {
    Write-Host "Get-Counter Error: $_"
}

Write-Host "`n--- Raw Perf Data Debug ---"
$raw = Get-CimInstance Win32_PerfRawData_PerfProc_Process | Where-Object { $_.Name -like "chrome*" }
$raw | Select-Object Name, IDProcess, PercentProcessorTime, Timestamp_Sys100NS | Format-Table
