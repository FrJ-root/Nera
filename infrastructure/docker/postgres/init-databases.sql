-- infrastructure/docker/postgres/init-databases.sql

-- 1. Création des bases de données
CREATE DATABASE nera_auth;
CREATE DATABASE nera_consumption;
CREATE DATABASE nera_analytics;
CREATE DATABASE nera_alerting;
CREATE DATABASE nera_ai;
CREATE DATABASE nera_reporting;

-- 2. Attribution des droits
GRANT ALL PRIVILEGES ON DATABASE nera_auth TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_consumption TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_analytics TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_alerting TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_ai TO nera;
GRANT ALL PRIVILEGES ON DATABASE nera_reporting TO nera;

-- 3. Installation des extensions
-- IMPORTANT : Les commandes \c doivent être suivies d'un saut de ligne LF

\c nera_auth
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

\c nera_consumption
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

\c nera_analytics
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

\c nera_alerting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

\c nera_ai
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

\c nera_reporting
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";