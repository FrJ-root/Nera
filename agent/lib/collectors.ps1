# ══════════════════════════════════════════════════════════════
# NERA Agent - Windows Collectors Library
# ══════════════════════════════════════════════════════════════

function Get-NeraCpuUsage {
    $cpu = Get-CimInstance Win32_Processor | Measure-Object -Property LoadPercentage -Average
    $cores = (Get-CimInstance Win32_Processor).NumberOfLogicalProcessors
    
    return @{
        UsagePercent = [math]::Round($cpu.Average, 1)
        CoreCount    = $cores
    }
}

function Get-NeraMemoryUsage {
    $os = Get-CimInstance Win32_OperatingSystem
    $totalMb = [math]::Round($os.TotalVisibleMemorySize / 1024, 0)
    $freeMb = [math]::Round($os.FreePhysicalMemory / 1024, 0)
    $usedMb = $totalMb - $freeMb
    
    $usage = 0
    if ($totalMb -gt 0) {
        $usage = [math]::Round(($usedMb / $totalMb) * 100, 1)
    }

    return @{
        UsagePercent = $usage
        UsedMb       = $usedMb
        TotalMb      = $totalMb
    }
}

function Get-NeraPowerEstimate {
    param([double]$CpuUsage)
    $basePower = 20
    $maxPower = 65
    
    $watts = $basePower + ($CpuUsage / 100 * ($maxPower - $basePower))
    return [math]::Round($watts, 2)
}

# C# Helper for Window Counting
# Used to find ALL visible windows per process, addressing Get-Process limitation.
$windowCode = @"
using System;
using System.Collections.Generic;
using System.Runtime.InteropServices;

public class WindowFinder {
    [DllImport("user32.dll")]
    private static extern bool EnumWindows(EnumWindowsProc enumProc, IntPtr lParam);

    [DllImport("user32.dll")]
    private static extern uint GetWindowThreadProcessId(IntPtr hWnd, out uint lpdwProcessId);

    [DllImport("user32.dll")]
    private static extern bool IsWindowVisible(IntPtr hWnd);

    [DllImport("user32.dll", CharSet = CharSet.Unicode)]
    private static extern int GetWindowText(IntPtr hWnd, System.Text.StringBuilder lpString, int nMaxCount);

    private delegate bool EnumWindowsProc(IntPtr hWnd, IntPtr lParam);
    
    public static Dictionary<int, int> GetWindowCounts() {
        var counts = new Dictionary<int, int>();
        
        EnumWindows((hWnd, lParam) => {
            if (IsWindowVisible(hWnd)) {
                System.Text.StringBuilder sb = new System.Text.StringBuilder(256);
                GetWindowText(hWnd, sb, 256);
                // Filter windows with titles (basic taskbar logic)
                if (sb.Length > 0 && sb.ToString() != "Program Manager") {
                    uint pid;
                    GetWindowThreadProcessId(hWnd, out pid);
                    if (!counts.ContainsKey((int)pid)) counts[(int)pid] = 0;
                    counts[(int)pid]++;
                }
            }
            return true;
        }, IntPtr.Zero);
        
        return counts;
    }
}
"@

# Add type if not already added
if (-not ([System.Management.Automation.PSTypeName]'WindowFinder').Type) {
    Add-Type -TypeDefinition $windowCode -Language CSharp
}

function Get-NeraApplications {
    # 1. Get CPU Data (Raw Delta Calculation)
    # Get-Counter is flaky, so we calc raw deltas from CIM.
    $cpuMap = @{}
    
    $cores = (Get-CimInstance Win32_Processor).NumberOfLogicalProcessors
    if ($cores -eq 0) { $cores = 1 }

    try {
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
                    # Usage = (N2 - N1) / (D2 - D1) * 100
                    $usage = (($n2 - $n1) / ($d2 - $d1)) * 100
                    $usageTotal = $usage / $cores
                    
                    if ($usageTotal -lt 0) { $usageTotal = 0 }
                    # FIX: Cast to [int] for consistent key type with Get-Process.Id
                    $cpuMap[[int]$r2.IDProcess] = $usageTotal
                }
            }
        }

    } catch {
        # Fallback empty
    }

    # 2. Get Window Counts via C#
    $winCounts = [WindowFinder]::GetWindowCounts()

    # 3. Get all processes
    $allProcesses = Get-Process

    # 4. Aggregate processes by Name
    $aggregated = @{}

    foreach ($proc in $allProcesses) {
        $name = $proc.ProcessName
        
        if ($name -eq "Idle" -or $name -eq "_Total" -or $name -eq "System") { continue }
        if ($name -eq "vmmem") { continue } 

        if (-not $aggregated.ContainsKey($name)) {
            $aggregated[$name] = @{
                Name = $name
                ProcessIds = @()
                TotalMemory = [int64]0 
                TotalCpu = [double]0
                WindowCount = 0
                Paths = @()
                StartTimes = @()
            }
        }

        $entry = $aggregated[$name]
        $entry.ProcessIds += $proc.Id
        $entry.TotalMemory += $proc.WorkingSet64

        if ($cpuMap.ContainsKey($proc.Id)) {
            $entry.TotalCpu += $cpuMap[$proc.Id]
        }

        # Use C# counted windows for this PID
        if ($winCounts.ContainsKey($proc.Id)) {
            $entry.WindowCount += $winCounts[$proc.Id]
        }

        try { if ($proc.Path) { $entry.Paths += $proc.Path } } catch {}
        try { if ($proc.StartTime) { $entry.StartTimes += $proc.StartTime } } catch {}
    }

    # 5. Result List
    $appList = @()
    
    foreach ($key in $aggregated.Keys) {
        $entry = $aggregated[$key]

        $memMb = [math]::Round($entry.TotalMemory / 1MB, 1)
        
        # --- Strict Filtering ---
        if ($entry.WindowCount -eq 0) {
            continue
        }

        $noiseApps = @("TextInputHost", "LockApp") 
        if ($noiseApps -contains $entry.Name) { continue }
        
        $path = ""
        if ($entry.Paths.Count -gt 0) { $path = $entry.Paths[0] }

        $startedAt = (Get-Date).ToUniversalTime().ToString("yyyy-MM-ddTHH:mm:ssZ")
        if ($entry.StartTimes.Count -gt 0) {
            $minTime = $entry.StartTimes | Sort-Object | Select-Object -First 1
            $startedAt = $minTime.ToUniversalTime().ToString("yyyy-MM-ddTHH:mm:ssZ")
        }

        $appList += @{
            name         = $entry.Name
            path         = $path
            processId    = $entry.ProcessIds[0]
            cpuPercent   = [math]::Round($entry.TotalCpu, 1)
            memoryMb     = $memMb
            windowCount  = $entry.WindowCount
            isForeground = $false 
            startedAt    = $startedAt
        }
    }
    
    return $appList | Sort-Object WindowCount, memoryMb -Descending
}
