param(
    [Parameter(Position=0)]
    [ValidateSet("up", "down", "status", "logs", "reset", "urls", "setup", "verify", "help")]
    [string]$Command = "help"
)

# Colors
$Green = "Green"
$Yellow = "Yellow"
$Red = "Red"
$Blue = "Cyan"

# Docker Compose path
$DockerComposePath = "infrastructure/docker"

function Write-ColorOutput($ForegroundColor) {
    $fc = $host.UI.RawUI. ForegroundColor
    $host.UI.RawUI.ForegroundColor = $ForegroundColor
    if ($args) {
        Write-Output $args
    }
    $host. UI.RawUI.ForegroundColor = $fc
}

function Show-Help {
    Write-Host ""
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host "  🌱 NERA - Commandes disponibles (Windows)" -ForegroundColor $Green
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host ""
    Write-Host "  .\infra.ps1 setup    - Configuration initiale du projet" -ForegroundColor $Yellow
    Write-Host "  .\infra.ps1 up       - Démarrer l'infrastructure Docker" -ForegroundColor $Yellow
    Write-Host "  .\infra. ps1 down     - Arrêter l'infrastructure" -ForegroundColor $Yellow
    Write-Host "  .\infra.ps1 status   - État des containers" -ForegroundColor $Yellow
    Write-Host "  .\infra. ps1 logs     - Voir les logs" -ForegroundColor $Yellow
    Write-Host "  .\infra.ps1 reset    - Reset complet (supprime données)" -ForegroundColor $Yellow
    Write-Host "  .\infra. ps1 urls     - Afficher les URLs des services" -ForegroundColor $Yellow
    Write-Host "  .\infra.ps1 verify   - Vérifier l'infrastructure" -ForegroundColor $Yellow
    Write-Host "  .\infra. ps1 help     - Afficher cette aide" -ForegroundColor $Yellow
    Write-Host ""
}

function Start-Infrastructure {
    Write-Host ""
    Write-Host "🚀 Démarrage de l'infrastructure NERA..." -ForegroundColor $Green
    Write-Host ""

    Push-Location $DockerComposePath
    docker compose up -d
    Pop-Location

    Write-Host ""
    Write-Host "⏳ Attente du démarrage des services (30 secondes)..." -ForegroundColor $Yellow
    Start-Sleep -Seconds 30

    Write-Host ""
    Write-Host "✅ Infrastructure démarrée!" -ForegroundColor $Green
    Show-Urls
}

function Stop-Infrastructure {
    Write-Host ""
    Write-Host "🛑 Arrêt de l'infrastructure..." -ForegroundColor $Yellow

    Push-Location $DockerComposePath
    docker compose down
    Pop-Location

    Write-Host "✅ Infrastructure arrêtée" -ForegroundColor $Green
}

function Show-Status {
    Write-Host ""
    Write-Host "📊 État des containers:" -ForegroundColor $Blue
    Write-Host ""

    Push-Location $DockerComposePath
    docker compose ps
    Pop-Location
}

function Show-Logs {
    Push-Location $DockerComposePath
    docker compose logs -f
    Pop-Location
}

function Reset-Infrastructure {
    Write-Host ""
    Write-Host "⚠️  ATTENTION: Cette action va supprimer toutes les données!" -ForegroundColor $Red
    $confirm = Read-Host "Êtes-vous sûr?  (oui/non)"

    if ($confirm -eq "oui") {
        Push-Location $DockerComposePath
        docker compose down -v --remove-orphans
        Pop-Location
        Write-Host "✅ Reset terminé" -ForegroundColor $Green
    } else {
        Write-Host "❌ Opération annulée" -ForegroundColor $Yellow
    }
}

function Show-Urls {
    Write-Host ""
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host "  🌐 URLs des services NERA" -ForegroundColor $Green
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host ""
    Write-Host "  Infrastructure:" -ForegroundColor $Yellow
    Write-Host "  ─────────────────────────────────────────────────────────────"
    Write-Host "  🔍 Consul:            http://localhost:8500"
    Write-Host "  🚪 Kong Proxy:       http://localhost:8000"
    Write-Host "  🚪 Kong Admin:       http://localhost:8001"
    Write-Host "  🚪 Konga UI:         http://localhost:1337"
    Write-Host ""
    Write-Host "  Bases de données:" -ForegroundColor $Yellow
    Write-Host "  ─────────────────────────────────────────────────────────────"
    Write-Host "  🔧 pgAdmin:          http://localhost:5050"
    Write-Host "     └─ Email:  admin@nera. io | Password: admin123"
    Write-Host "  🔴 Redis Commander:   http://localhost:8084"
    Write-Host ""
    Write-Host "  Messaging & Storage:" -ForegroundColor $Yellow
    Write-Host "  ─────────────────────────────────────────────────────────────"
    Write-Host "  📨 Kafka UI:         http://localhost:8085"
    Write-Host "  📦 MinIO:            http://localhost:9001"
    Write-Host "     └─ User: nera_minio | Password: nera_minio_password"
    Write-Host "  📧 Mailhog:          http://localhost:8025"
    Write-Host ""
    Write-Host "  Services (à démarrer par les devs):" -ForegroundColor $Yellow
    Write-Host "  ─────────────────────────────────────────────────────────────"
    Write-Host "  🔐 Auth:              http://localhost:8081/q/swagger-ui"
    Write-Host "  📊 Consumption:      http://localhost:8082/q/swagger-ui"
    Write-Host "  📈 Analytics:        http://localhost:8083/q/swagger-ui"
    Write-Host "  🤖 AI:               http://localhost:8088/q/swagger-ui"
    Write-Host "  🚨 Alerting:         http://localhost:8086/q/swagger-ui"
    Write-Host "  📄 Reporting:        http://localhost:8087/q/swagger-ui"
    Write-Host "  ⚛️  Frontend:         http://localhost:3000"
    Write-Host ""
}

function Initialize-Setup {
    Write-Host ""
    Write-Host "🔧 Configuration initiale NERA..." -ForegroundColor $Green

    if (-not (Test-Path ". env")) {
        Copy-Item ". env.example" ". env"
        Write-Host "✅ Fichier .env créé" -ForegroundColor $Green
    } else {
        Write-Host "⚠️  Fichier .env existe déjà" -ForegroundColor $Yellow
    }

    Write-Host ""
    Write-Host "📋 Prochaines étapes:" -ForegroundColor $Yellow
    Write-Host "  1. Éditer le fichier . env avec vos configurations"
    Write-Host "  2. Lancer:  .\infra. ps1 up"
    Write-Host "  3. Vérifier:  .\infra. ps1 status"
    Write-Host ""
}

function Test-Infrastructure {
    Write-Host ""
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host "  🔍 Vérification de l'infrastructure NERA" -ForegroundColor $Green
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host ""

    $passed = 0
    $failed = 0

    # Check Docker
    Write-Host "Vérification Docker..." -ForegroundColor $Yellow
    try {
        $dockerInfo = docker info 2>&1
        if ($LASTEXITCODE -eq 0) {
            Write-Host "  ✅ Docker est démarré" -ForegroundColor $Green
            $passed++
        } else {
            Write-Host "  ❌ Docker n'est pas démarré" -ForegroundColor $Red
            $failed++
        }
    } catch {
        Write-Host "  ❌ Docker n'est pas installé" -ForegroundColor $Red
        $failed++
    }

    # Check containers
    Write-Host ""
    Write-Host "Vérification des containers..." -ForegroundColor $Yellow

    $containers = @(
        "nera-consul",
        "nera-kong",
        "nera-postgres",
        "nera-timescaledb",
        "nera-redis",
        "nera-kafka",
        "nera-kafka-ui",
        "nera-pgadmin",
        "nera-mailhog",
        "nera-minio"
    )

    foreach ($container in $containers) {
        $status = docker ps --filter "name=$container" --format "{{.Status}}" 2>&1
        if ($status -match "Up") {
            Write-Host "  ✅ $container est running" -ForegroundColor $Green
            $passed++
        } else {
            Write-Host "  ❌ $container n'est pas running" -ForegroundColor $Red
            $failed++
        }
    }

    # Check HTTP endpoints
    Write-Host ""
    Write-Host "Vérification des endpoints HTTP..." -ForegroundColor $Yellow

    $endpoints = @{
        "Consul" = "http://localhost:8500/v1/status/leader"
        "Kong Admin" = "http://localhost:8001/status"
        "Kafka UI" = "http://localhost:8085"
        "pgAdmin" = "http://localhost:5050"
        "Mailhog" = "http://localhost:8025"
        "MinIO" = "http://localhost:9001"
    }

    foreach ($endpoint in $endpoints. GetEnumerator()) {
        try {
            $response = Invoke-WebRequest -Uri $endpoint.Value -UseBasicParsing -TimeoutSec 5 -ErrorAction SilentlyContinue
            if ($response.StatusCode -eq 200) {
                Write-Host "  ✅ $($endpoint.Key) est accessible" -ForegroundColor $Green
                $passed++
            } else {
                Write-Host "  ⚠️  $($endpoint.Key) retourne $($response.StatusCode)" -ForegroundColor $Yellow
            }
        } catch {
            Write-Host "  ❌ $($endpoint.Key) n'est pas accessible" -ForegroundColor $Red
            $failed++
        }
    }

    # Summary
    Write-Host ""
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host "  📊 Résumé" -ForegroundColor $Green
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor $Blue
    Write-Host ""
    Write-Host "  ✅ Passed: $passed" -ForegroundColor $Green
    Write-Host "  ❌ Failed: $failed" -ForegroundColor $Red
    Write-Host ""

    if ($failed -eq 0) {
        Write-Host "  🎉 INFRASTRUCTURE PRÊTE! Les développeurs peuvent commencer!" -ForegroundColor $Green
    } else {
        Write-Host "  ⚠️  Des problèmes ont été détectés.  Vérifiez les erreurs ci-dessus." -ForegroundColor $Yellow
    }
    Write-Host ""
}

# Main
switch ($Command) {
    "up" { Start-Infrastructure }
    "down" { Stop-Infrastructure }
    "status" { Show-Status }
    "logs" { Show-Logs }
    "reset" { Reset-Infrastructure }
    "urls" { Show-Urls }
    "setup" { Initialize-Setup }
    "verify" { Test-Infrastructure }
    "help" { Show-Help }
    default { Show-Help }
}