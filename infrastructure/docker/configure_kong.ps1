# configure_kong.ps1
$KONG_ADMIN_URL = "http://localhost:8001"

$services = @(
    @{ name="auth-service"; url="http://dev-auth-service:8081"; path="/auth" },
    @{ name="consumption-service"; url="http://dev-consumption-service:8082"; path="/consumption" },
    @{ name="analytics-service"; url="http://dev-analytics-service:8083"; path="/analytics" },
    @{ name="reporting-service"; url="http://dev-reporting-service:8087"; path="/reporting" },
    @{ name="alerting-service"; url="http://dev-alerting-service:8087"; path="/alerting" },
    @{ name="ai-service"; url="http://nera-ai-service:8089"; path="/ai" }
)

Write-Host "🚀 Starting Kong Configuration..." -ForegroundColor Cyan

foreach ($svc in $services) {
    Write-Host "----------------------------------"
    Write-Host "Configuring $($svc.name)..." -ForegroundColor Yellow

    # 1. Clean up existing service/route if any (optional but safer for dev)
    try {
        Invoke-RestMethod -Uri "$KONG_ADMIN_URL/services/$($svc.name)" -Method Delete -ErrorAction SilentlyContinue
    } catch {}

    # 2. Create Service
    $serviceData = @{
        name = $svc.name
        url  = $svc.url
    }
    $createdSvc = Invoke-RestMethod -Uri "$KONG_ADMIN_URL/services" -Method Post -Body ($serviceData | ConvertTo-Json) -ContentType "application/json"
    Write-Host "✅ Service created: $($svc.name)"

    # 3. Create Route
    $routeData = @{
        paths = @($svc.path)
        strip_path = $true
    }
    $createdRoute = Invoke-RestMethod -Uri "$KONG_ADMIN_URL/services/$($svc.name)/routes" -Method Post -Body ($routeData | ConvertTo-Json) -ContentType "application/json"
    Write-Host "✅ Route created for $($svc.path)"
}

# 4. Global CORS Plugin
Write-Host "----------------------------------"
Write-Host "Enabling Global CORS Plugin..." -ForegroundColor Yellow
$corsData = @{
    name = "cors"
    config = @{
        origins = @("*")
        methods = @("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD")
        headers = @("Accept", "Accept-Version", "Content-Length", "Content-MD5", "Content-Type", "Date", "Authorization", "X-API-Key")
        exposed_headers = @("X-Auth-Token")
        credentials = $true
        max_age = 3600
    }
}
try {
    Invoke-RestMethod -Uri "$KONG_ADMIN_URL/plugins" -Method Post -Body ($corsData | ConvertTo-Json) -ContentType "application/json"
    Write-Host "✅ Global CORS enabled"
} catch {
    Write-Host "⚠️ CORS plugin might already be enabled" -ForegroundColor Gray
}

Write-Host "----------------------------------"
Write-Host "🎉 Kong Configuration Complete!" -ForegroundColor Green
Write-Host "Proxy entry point: http://localhost:8000" -ForegroundColor Cyan
