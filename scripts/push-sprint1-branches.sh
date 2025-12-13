#!/bin/bash
# scripts/push-sprint1-branches.sh
# À exécuter par le Scrum Master

set -e

echo "🚀 Push des branches Sprint 1 vers origin..."

# Tableau des branches (préfixe NERA)
branches=(
    # Auth Service
    "feature/NERA-001-auth-service-setup"
    "feature/NERA-002-auth-jwt-implementation"
    "feature/NERA-003-auth-user-management"

    # Consumption Service
    "feature/NERA-010-consumption-service-setup"
    "feature/NERA-011-consumption-ingest-endpoint"
    "feature/NERA-012-consumption-device-management"

    # Analytics Service
    "feature/NERA-020-analytics-service-setup"
    "feature/NERA-021-analytics-ecoscore-calculation"
    "feature/NERA-022-analytics-carbon-footprint"

    # AI Service
    "feature/NERA-030-ai-service-setup"
    "feature/NERA-031-ai-langchain4j-integration"
    "feature/NERA-032-ai-chatbot-endpoint"

    # Alerting Service
    "feature/NERA-040-alerting-service-setup"
    "feature/NERA-041-alerting-rules-engine"

    # Reporting Service
    "feature/NERA-050-reporting-service-setup"
    "feature/NERA-051-reporting-pdf-generation"

    # Web Frontend
    "feature/NERA-060-web-project-setup"
    "feature/NERA-061-web-auth-pages"
    "feature/NERA-062-web-dashboard"

    # Agent Shell
    "feature/NERA-070-agent-core-structure"
    "feature/NERA-071-agent-collectors"
    "feature/NERA-072-agent-api-sync"

    # Common Packages
    "feature/NERA-080-common-models"
    "feature/NERA-081-common-utils"
)

for branch in "${branches[@]}"; do
    echo "📤 Pushing branch: $branch"
    git checkout "$branch"
    git push -u origin "$branch"
done

git checkout develop
echo "✅ Toutes les branches ont été poussées vers origin !"
