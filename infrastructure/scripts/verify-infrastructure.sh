#!/bin/bash
set -e

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

# Counters
PASSED=0
FAILED=0
WARNINGS=0

# ═══════════════════════════════════════════════════════════════════════════
# FONCTIONS UTILITAIRES
# ═══════════════════════════════════════════════════════════════════════════

print_header() {
    echo ""
    echo -e "${BLUE}═══════════════════════════════════════════════════════════════${NC}"
    echo -e "${BLUE}  $1${NC}"
    echo -e "${BLUE}═══════════════════════════════════════════════════════════════${NC}"
    echo ""
}

check_pass() {
    echo -e "  ${GREEN}✅ PASS${NC} - $1"
    ((PASSED++))
}

check_fail() {
    echo -e "  ${RED}❌ FAIL${NC} - $1"
    ((FAILED++))
}

check_warn() {
    echo -e "  ${YELLOW}⚠️  WARN${NC} - $1"
    ((WARNINGS++))
}

check_service() {
    local name=$1
    local url=$2
    local expected_code=${3:-200}

    local response=$(curl -s -o /dev/null -w "%{http_code}" "$url" 2>/dev/null || echo "000")

    if [ "$response" = "$expected_code" ]; then
        check_pass "$name is accessible ($url)"
        return 0
    else
        check_fail "$name is not accessible ($url) - Got: $response, Expected: $expected_code"
        return 1
    fi
}

check_container() {
    local name=$1

    if docker ps --format '{{.Names}}' | grep -q "^${name}$"; then
        local status=$(docker inspect --format='{{. State.Health.Status}}' "$name" 2>/dev/null || echo "running")
        if [ "$status" = "healthy" ] || [ "$status" = "running" ]; then
            check_pass "Container $name is running"
            return 0
        else
            check_warn "Container $name is running but status is:  $status"
            return 1
        fi
    else
        check_fail "Container $name is not running"
        return 1
    fi
}

check_port() {
    local port=$1
    local name=$2

    if nc -z localhost "$port" 2>/dev/null; then
        check_pass "Port $port ($name) is open"
        return 0
    else
        check_fail "Port $port ($name) is not open"
        return 1
    fi
}

# ═══════════════════════════════════════════════════════════════════════════
# VÉRIFICATIONS
# ═══════════════════════════════════════════════════════════════════════════

echo ""
echo -e "${GREEN}╔═══════════════════════════════════════════════════════════════╗${NC}"
echo -e "${GREEN}║     🌱 NERA - Vérification Infrastructure                     ║${NC}"
echo -e "${GREEN}║     Scrum Master Checklist                                    ║${NC}"
echo -e "${GREEN}╚═══════════════════════════════════════════════════════════════╝${NC}"

# ─────────────────────────────────────────────────────────────────────────────
print_header "1️⃣  VÉRIFICATION DOCKER"
# ─────────────────────────────────────────────────────────────────────────────

if command -v docker &> /dev/null; then
    check_pass "Docker is installed"

    if docker info &> /dev/null; then
        check_pass "Docker daemon is running"
    else
        check_fail "Docker daemon is not running"
    fi
else
    check_fail "Docker is not installed"
fi

if command -v docker compose &> /dev/null; then
    check_pass "Docker Compose is installed"
else
    check_fail "Docker Compose is not installed"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "2️⃣  VÉRIFICATION DES CONTAINERS"
# ─────────────────────────────────────────────────────────────────────────────

check_container "nera-consul"
check_container "nera-kong"
check_container "nera-postgres"
check_container "nera-timescaledb"
check_container "nera-redis"
check_container "nera-kafka"
check_container "nera-kafka-ui"
check_container "nera-pgadmin"
check_container "nera-mailhog"
check_container "nera-minio"

# ─────────────────────────────────────────────────────────────────────────────
print_header "3️⃣  VÉRIFICATION DES PORTS"
# ─────────────────────────────────────────────────────────────────────────────

check_port 8500 "Consul"
check_port 8000 "Kong Proxy"
check_port 8001 "Kong Admin"
check_port 5432 "PostgreSQL"
check_port 5433 "TimescaleDB"
check_port 6379 "Redis"
check_port 9094 "Kafka"
check_port 8085 "Kafka UI"
check_port 5050 "pgAdmin"
check_port 8025 "Mailhog"
check_port 9000 "MinIO API"
check_port 9001 "MinIO Console"

# ─────────────────────────────────────────────────────────────────────────────
print_header "4️⃣  VÉRIFICATION DES SERVICES HTTP"
# ─────────────────────────────────────────────────────────────────────────────

check_service "Consul UI" "http://localhost:8500/ui/"
check_service "Kong Admin" "http://localhost:8001/status"
check_service "Kafka UI" "http://localhost:8085"
check_service "pgAdmin" "http://localhost:5050"
check_service "Mailhog" "http://localhost:8025"
check_service "MinIO Console" "http://localhost:9001"

# ─────────────────────────────────────────────────────────────────────────────
print_header "5️⃣  VÉRIFICATION POSTGRESQL"
# ─────────────────────────────────────────────────────────────────────────────

# Test connexion PostgreSQL
if docker exec nera-postgres pg_isready -U nera > /dev/null 2>&1; then
    check_pass "PostgreSQL is accepting connections"

    # Vérifier les bases de données
    DATABASES=$(docker exec nera-postgres psql -U nera -d nera_main -t -c "SELECT datname FROM pg_database WHERE datname LIKE 'nera_%';" 2>/dev/null | tr -d ' ')

    for db in nera_auth nera_analytics nera_alerting nera_ai nera_reporting; do
        if echo "$DATABASES" | grep -q "$db"; then
            check_pass "Database $db exists"
        else
            check_fail "Database $db does not exist"
        fi
    done
else
    check_fail "PostgreSQL is not accepting connections"
fi

# Test connexion TimescaleDB
if docker exec nera-timescaledb pg_isready -U nera -d nera_consumption > /dev/null 2>&1; then
    check_pass "TimescaleDB is accepting connections"

    # Vérifier l'extension TimescaleDB
    TIMESCALE=$(docker exec nera-timescaledb psql -U nera -d nera_consumption -t -c "SELECT extname FROM pg_extension WHERE extname='timescaledb';" 2>/dev/null | tr -d ' ')
    if [ "$TIMESCALE" = "timescaledb" ]; then
        check_pass "TimescaleDB extension is installed"
    else
        check_warn "TimescaleDB extension might not be installed"
    fi
else
    check_fail "TimescaleDB is not accepting connections"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "6️⃣  VÉRIFICATION REDIS"
# ─────────────────────────────────────────────────────────────────────────────

REDIS_PING=$(docker exec nera-redis redis-cli -a nera_redis_password ping 2>/dev/null)
if [ "$REDIS_PING" = "PONG" ]; then
    check_pass "Redis is responding to PING"
else
    check_fail "Redis is not responding"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "7️⃣  VÉRIFICATION KAFKA"
# ─────────────────────────────────────────────────────────────────────────────

# Vérifier que Kafka répond
if docker exec nera-kafka kafka-broker-api-versions. sh --bootstrap-server localhost:9092 > /dev/null 2>&1; then
    check_pass "Kafka broker is responding"

    # Vérifier les topics
    TOPICS=$(docker exec nera-kafka kafka-topics. sh --list --bootstrap-server localhost:9092 2>/dev/null)

    for topic in consumption. events analytics. events alerts.events users.events; do
        if echo "$TOPICS" | grep -q "$topic"; then
            check_pass "Kafka topic '$topic' exists"
        else
            check_warn "Kafka topic '$topic' does not exist (will be auto-created)"
        fi
    done
else
    check_fail "Kafka broker is not responding"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "8️⃣  VÉRIFICATION CONSUL (Service Discovery)"
# ─────────────────────────────────────────────────────────────────────────────

CONSUL_STATUS=$(curl -s http://localhost:8500/v1/status/leader 2>/dev/null)
if [ -n "$CONSUL_STATUS" ] && [ "$CONSUL_STATUS" != "\"\"" ]; then
    check_pass "Consul has a leader elected"
else
    check_fail "Consul does not have a leader"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "9️⃣  VÉRIFICATION MINIO (S3)"
# ─────────────────────────────────────────────────────────────────────────────

MINIO_HEALTH=$(curl -s http://localhost:9000/minio/health/live 2>/dev/null)
if [ "$MINIO_HEALTH" = "" ] || curl -s -o /dev/null -w "%{http_code}" http://localhost:9000/minio/health/live | grep -q "200"; then
    check_pass "MinIO is healthy"

    # Vérifier les buckets
    BUCKETS=$(docker exec nera-minio mc ls nera/ 2>/dev/null || echo "")
    for bucket in reports exports agent-packages; do
        if echo "$BUCKETS" | grep -q "$bucket"; then
            check_pass "MinIO bucket '$bucket' exists"
        else
            check_warn "MinIO bucket '$bucket' might not exist"
        fi
    done
else
    check_fail "MinIO is not healthy"
fi

# ─────────────────────────────────────────────────────────────────────────────
print_header "🔟  VÉRIFICATION FICHIERS CONFIGURATION"
# ─────────────────────────────────────────────────────────────────────────────

if [ -f ". env" ]; then
    check_pass ". env file exists"
else
    check_fail ".env file does not exist (run:  make setup)"
fi

if [ -f "infrastructure/docker/docker-compose.yml" ]; then
    check_pass "docker-compose.yml exists"
else
    check_fail "docker-compose.yml does not exist"
fi

if [ -f "Makefile" ]; then
    check_pass "Makefile exists"
else
    check_warn "Makefile does not exist"
fi

# ═══════════════════════════════════════════════════════════════════════════
# RÉSUMÉ
# ═══════════════════════════════════════════════════════════════════════════

print_header "📊 RÉSUMÉ DE LA VÉRIFICATION"

echo -e "  ${GREEN}✅ Passed: ${NC}   $PASSED"
echo -e "  ${YELLOW}⚠️  Warnings: ${NC} $WARNINGS"
echo -e "  ${RED}❌ Failed:${NC}   $FAILED"
echo ""

TOTAL=$((PASSED + FAILED))
SCORE=$((PASSED * 100 / TOTAL))

if [ $FAILED -eq 0 ]; then
    echo -e "${GREEN}═══════════════════════════════════════════════════════════════${NC}"
    echo -e "${GREEN}  🎉 INFRASTRUCTURE PRÊTE!  Les développeurs peuvent commencer! ${NC}"
    echo -e "${GREEN}═══════════════════════════════════════════════════════════════${NC}"
    exit 0
elif [ $FAILED -le 3 ]; then
    echo -e "${YELLOW}═══════════════════════════════════════════════════════════════${NC}"
    echo -e "${YELLOW}  ⚠️  Infrastructure partiellement prête.  Corriger les erreurs.${NC}"
    echo -e "${YELLOW}═══════════════════════════════════════════════════════════════${NC}"
    exit 1
else
    echo -e "${RED}═══════════════════════════════════════════════════════════════${NC}"
    echo -e "${RED}  ❌ Infrastructure NON PRÊTE.  Trop d'erreurs à corriger.${NC}"
    echo -e "${RED}═══════════════════════════════════════════════════════════════${NC}"
    exit 2
fi