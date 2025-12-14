-- infrastructure/docker/postgres/init-databases.sql
-- 🗄️ Initialisation des bases de données NERA
-- Exécuté automatiquement au premier démarrage de PostgreSQL

-- ═══════════════════════════════════════════════════════════════════════════
-- CRÉER LES BASES DE DONNÉES POUR CHAQUE SERVICE
-- ═══════════════════════════════════════════════════════════════════════════

-- Base pour Auth Service (DEV1)
CREATE DATABASE nera_auth;
GRANT ALL PRIVILEGES ON DATABASE nera_auth TO nera;

-- Base pour Analytics Service (DEV3)
CREATE DATABASE nera_analytics;
GRANT ALL PRIVILEGES ON DATABASE nera_analytics TO nera;

-- Base pour Alerting Service (DEV4)
CREATE DATABASE nera_alerting;
GRANT ALL PRIVILEGES ON DATABASE nera_alerting TO nera;

-- Base pour AI Service (DEV4)
CREATE DATABASE nera_ai;
GRANT ALL PRIVILEGES ON DATABASE nera_ai TO nera;

-- Base pour Reporting Service (DEV5)
CREATE DATABASE nera_reporting;
GRANT ALL PRIVILEGES ON DATABASE nera_reporting TO nera;

-- (Optionnel) Base pour Keycloak si utilisé
-- CREATE DATABASE nera_keycloak;
-- GRANT ALL PRIVILEGES ON DATABASE nera_keycloak TO nera;

-- ═══════════════════════════════════════════════════════════════════════════
-- EXTENSIONS COMMUNES
-- ═══════════════════════════════════════════════════════════════════════════

c nera_auth
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

c nera_analytics
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

c nera_alerting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

c nera_ai
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "vector";  -- Pour les embeddings IA (si pg_vector installé)

c nera_reporting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ═══════════════════════════════════════════════════════════════════════════
-- CONFIRMATION
-- ═══════════════════════════════════════════════════════════════════════════

echo ''
echo '════════════════════════════════════════════════════════════════════'
echo '  ✅ NERA Databases created successfully!'
echo '════════════════════════════════════════════════════════════════════'
echo ''
echo '  PostgreSQL (port 5432):'
echo '    • nera_auth       → Auth Service (DEV1)'
echo '    • nera_analytics  → Analytics Service (DEV3)'
echo '    • nera_alerting   → Alerting Service (DEV4)'
echo '    • nera_ai         → AI Service (DEV4)'
echo '    • nera_reporting  → Reporting Service (DEV5)'
echo ''
echo '  TimescaleDB (port 5433):'
echo '    • nera_consumption → Consumption Service (DEV2)'
echo ''
echo '  Connection:  postgresql://nera:nera_password@localhost:5432/<db>'
echo ''