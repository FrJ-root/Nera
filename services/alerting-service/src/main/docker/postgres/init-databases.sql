--services/alerting-service/src/main/docker/postgres


-- Create database for Alerting Service
CREATE DATABASE alerting_db;
CREATE USER alerting_user WITH ENCRYPTED PASSWORD 'alerting_pass';
GRANT ALL PRIVILEGES ON DATABASE alerting_db TO alerting_user;

-- We can create others for your squadmates later (Auth, Reporting, etc.)
CREATE DATABASE auth_db;
CREATE DATABASE reporting_db;