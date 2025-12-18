$chrome = Get-Process chrome -ErrorAction SilentlyContinue
if ($chrome) {
    Write-Output "Found $($chrome.Count) chrome processes."
    $windowed = $chrome | Where-Object { $_.MainWindowHandle -ne 0 }
    Write-Output "Found $($windowed.Count) chrome processes with MainWindowHandle != 0."
    foreach ($w in $windowed) {
        Write-Output "PID: $($w.Id), Title: '$($w.MainWindowTitle)', Handle: $($w.MainWindowHandle)"
    }
} else {
    Write-Output "No chrome process found."
}

Write-Output "`nChecking Counters..."
try {
    $c = Get-Counter "\Process(chrome*)\% Processor Time" -MaxSamples 1 -ErrorAction Stop
    Write-Output "Get-Counter returned $($c.CounterSamples.Count) samples."
    if ($c.CounterSamples.Count -gt 0) {
        $s = $c.CounterSamples[0]
        Write-Output "Sample 0: Path=$($s.Path) CookedValue=$($s.CookedValue)"
    }
} catch {
    Write-Output "Get-Counter Failed: $_"
}
