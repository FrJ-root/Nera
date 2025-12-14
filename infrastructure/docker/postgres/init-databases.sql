-- infrastructure/docker/postgres/init-databases.sql

-- 1. Création des bases de données
CREATE DATABASE nera_auth;
CREATE DATABASE nera_analytics;
CREATE DATABASE nera_alerting;
CREATE DATABASE nera_ai;
CREATE DATABASE nera_reporting;

-- 2. Attribution des droits (facultatif si l'utilisateur est déjà le owner, mais bonne pratique)
GRANT ALL PRIVILEGES ON DATABASE nera_auth TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_analytics TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_alerting TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_ai TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_reporting TO nera;

-- 3. Installation des extensions
-- Note : On se connecte à chaque base pour installer l'extension UUID
-- Cette syntaxe \c fonctionne car l'entrypoint utilise psql

\c nera_auth
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

\c nera_analytics
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

\c nera_alerting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

\c nera_ai
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
-- CREATE EXTENSION IF NOT EXISTS "vector"; -- ATTENTION: Nécessite l'image pgvector/pgvector, pas postgres:alpine

\c nera_reporting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";