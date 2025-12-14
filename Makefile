# Makefile
# 🛠️ NERA Project - Commands
# Stack:  Quarkus (Java 17) + React 18

.PHONY:  help setup infra-up infra-down infra-logs infra-status clean

# Colors
GREEN  := $(shell tput setaf 2)
YELLOW := $(shell tput setaf 3)
BLUE   := $(shell tput setaf 4)
RED    := $(shell tput setaf 1)
RESET  := $(shell tput sgr0)

# Default
help:
	@echo ""
	@echo "${BLUE}═══════════════════════════════════════════════════════════════${RESET}"
	@echo "${GREEN}  🌱 NERA - Commandes disponibles${RESET}"
	@echo "${BLUE}═══════════════════════════════════════════════════════════════${RESET}"
	@echo ""
	@echo "${YELLOW}Infrastructure (Scrum Master):${RESET}"
	@echo "  make setup           Configuration initiale du projet"
	@echo "  make infra-up        Démarrer toute l'infrastructure Docker"
	@echo "  make infra-down      Arrêter l'infrastructure"
	@echo "  make infra-logs      Voir les logs de l'infrastructure"
	@echo "  make infra-status    État des containers"
	@echo "  make infra-reset     Reset complet (supprime les données)"
	@echo ""
	@echo "${YELLOW}Services Quarkus (Développeurs):${RESET}"
	@echo "  make dev-auth        Lancer Auth Service (DEV1) - port 8081"
	@echo "  make dev-consumption Lancer Consumption Service (DEV2) - port 8082"
	@echo "  make dev-analytics   Lancer Analytics Service (DEV3) - port 8083"
	@echo "  make dev-ai          Lancer AI Service (DEV4) - port 8084"
	@echo "  make dev-alerting    Lancer Alerting Service (DEV4) - port 8086"
	@echo "  make dev-reporting   Lancer Reporting Service (DEV5) - port 8087"
	@echo ""
	@echo "${YELLOW}Frontend React (DEV5):${RESET}"
	@echo "  make dev-frontend    Lancer React App - port 3000"
	@echo "  make frontend-build  Build production du frontend"
	@echo ""
	@echo "${YELLOW}Utilitaires:${RESET}"
	@echo "  make clean           Nettoyer les artifacts"
	@echo "  make urls            Afficher les URLs des services"
	@echo "  make kong-config     Charger la config Kong"
	@echo ""

# ═══════════════════════════════════════════════════════════════════════════
# SETUP
# ═══════════════════════════════════════════════════════════════════════════

setup:
	@echo "${GREEN}🔧 Configuration initiale NERA... ${RESET}"
	@if [ ! -f . env ]; then \
		cp .env.example . env; \
		echo "${GREEN}✅ Fichier .env créé${RESET}"; \
	else \
		echo "${YELLOW}⚠️  Fichier .env existe déjà${RESET}"; \
	fi
	@echo ""
	@echo "${GREEN}📋 Prochaines étapes:${RESET}"
	@echo "  1. Éditer le fichier .env avec vos configurations"
	@echo "  2. Lancer:  make infra-up"
	@echo "  3. Vérifier:  make infra-status"
	@echo "  4. Voir les URLs: make urls"

# ═══════════════════════════════════════════════════════════════════════════
# INFRASTRUCTURE
# ═══════════════════════════════════════════════════════════════════════════

infra-up:
	@echo "${GREEN}🚀 Démarrage de l'infrastructure NERA...${RESET}"
	@echo ""
	cd infrastructure/docker && docker compose up -d
	@echo ""
	@echo "${GREEN}⏳ Attente du démarrage des services...${RESET}"
	@sleep 10
	@echo ""
	@make urls

infra-down:
	@echo "${YELLOW}🛑 Arrêt de l'infrastructure...${RESET}"
	cd infrastructure/docker && docker compose down
	@echo "${GREEN}✅ Infrastructure arrêtée${RESET}"

infra-logs:
	cd infrastructure/docker && docker compose logs -f

infra-status:
	@echo "${BLUE}📊 État des containers:${RESET}"
	@echo ""
	@cd infrastructure/docker && docker compose ps

infra-reset:
	@echo "${RED}⚠️  Reset complet de l'infrastructure (données supprimées)...${RESET}"
	@read -p "Êtes-vous sûr?  [y/N] " confirm && [ "$$confirm" = "y" ]
	cd infrastructure/docker && docker compose down -v --remove-orphans
	@echo "${GREEN}✅ Reset terminé${RESET}"

# ═══════════════════════════════════════════════════════════════════════════
# SERVICES QUARKUS
# ═══════════════════════════════════════════════════════════════════════════

dev-auth:
	@echo "${GREEN}🔐 Démarrage Auth Service (Quarkus)...${RESET}"
	cd services/auth-service && ./mvnw quarkus:dev -Dquarkus.http.port=8081

dev-consumption:
	@echo "${GREEN}📊 Démarrage Consumption Service (Quarkus)...${RESET}"
	cd services/consumption-service && ./mvnw quarkus:dev -Dquarkus.http.port=8082

dev-analytics:
	@echo "${GREEN}📈 Démarrage Analytics Service (Quarkus)...${RESET}"
	cd services/analytics-service && ./mvnw quarkus:dev -Dquarkus.http.port=8083

dev-ai:
	@echo "${GREEN}🤖 Démarrage AI Service (Quarkus)...${RESET}"
	cd services/ai-service && ./mvnw quarkus:dev -Dquarkus.http.port=8084

dev-alerting:
	@echo "${GREEN}🚨 Démarrage Alerting Service (Quarkus)...${RESET}"
	cd services/alerting-service && ./mvnw quarkus:dev -Dquarkus.http.port=8086

dev-reporting:
	@echo "${GREEN}📄 Démarrage Reporting Service (Quarkus)...${RESET}"
	cd services/reporting-service && ./mvnw quarkus:dev -Dquarkus.http.port=8087

# ═══════════════════════════════════════════════════════════════════════════
# FRONTEND REACT
# ═══════════════════════════════════════════════════════════════════════════

dev-frontend:
	@echo "${GREEN}⚛️  Démarrage Frontend React...${RESET}"
	cd apps/web && npm run dev

frontend-install:
	@echo "${GREEN}📦 Installation des dépendances React...${RESET}"
	cd apps/web && npm install

frontend-build:
	@echo "${GREEN}🏗️  Build production du frontend...${RESET}"
	cd apps/web && npm run build

# ═══════════════════════════════════════════════════════════════════════════
# KONG
# ═══════════════════════════════════════════════════════════════════════════

kong-config:
	@echo "${GREEN}🚪 Chargement de la configuration Kong...${RESET}"
	curl -X POST http://localhost:8001/config \
		-F config=@infrastructure/docker/kong/kong.yml
	@echo "${GREEN}✅ Configuration Kong chargée${RESET}"

# ═══════════════════════════════════════════════════════════════════════════
# URLS
# ═══════════════════════════════════════════════════════════════════════════

urls:
	@echo ""
	@echo "${BLUE}═══════════════════════════════════════════════════════════════${RESET}"
	@echo "${GREEN}  🌐 URLs des services NERA${RESET}"
	@echo "${BLUE}═══════════════════════════════════════════════════════════════${RESET}"
	@echo ""
	@echo "${YELLOW}Infrastructure: ${RESET}"
	@echo "  🔍 Consul:            http://localhost:8500"
	@echo "  🚪 Kong Proxy:       http://localhost:8000"
	@echo "  🚪 Kong Admin:       http://localhost:8001"
	@echo "  🚪 Konga UI:         http://localhost:1337"
	@echo ""
	@echo "${YELLOW}Bases de données:${RESET}"
	@echo "  🔧 pgAdmin:          http://localhost:5050"
	@echo "     └─ Email:  admin@nera.io | Password: admin123"
	@echo "  🔴 Redis Commander:  http://localhost:8084"
	@echo ""
	@echo "${YELLOW}Messaging:${RESET}"
	@echo "  📨 Kafka UI:         http://localhost:8085"
	@echo ""
	@echo "${YELLOW}Storage & Email:${RESET}"
	@echo "  📦 MinIO:            http://localhost:9001"
	@echo "     └─ User: nera_minio | Password: nera_minio_password"
	@echo "  📧 Mailhog:          http://localhost:8025"
	@echo ""
	@echo "${YELLOW}Services (à démarrer par les devs):${RESET}"
	@echo "  🔐 Auth:              http://localhost:8081/q/swagger-ui"
	@echo "  📊 Consumption:       http://localhost:8082/q/swagger-ui"
	@echo "  📈 Analytics:        http://localhost:8083/q/swagger-ui"
	@echo "  🤖 AI:               http://localhost:8084/q/swagger-ui"
	@echo "  🚨 Alerting:         http://localhost:8086/q/swagger-ui"
	@echo "  📄 Reporting:        http://localhost:8087/q/swagger-ui"
	@echo "  ⚛️  Frontend:         http://localhost:3000"
	@echo ""

# ═══════════════════════════════════════════════════════════════════════════
# CLEAN
# ═══════════════════════════════════════════════════════════════════════════

clean:
	@echo "${YELLOW}🧹 Nettoyage des artifacts...${RESET}"
	find . -name "target" -type d -exec rm -rf {} + 2>/dev/null || true
	find .  -name "node_modules" -type d -exec rm -rf {} + 2>/dev/null || true
	find .  -name ".quarkus" -type d -exec rm -rf {} + 2>/dev/null || true
	find .  -name "dist" -type d -exec rm -rf {} + 2>/dev/null || true
	@echo "${GREEN}✅ Nettoyage terminé${RESET}"