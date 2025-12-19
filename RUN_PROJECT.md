# How to Run the Nera Project 🚀

Follow these steps to start the complete environment (Infrastructure, Services, Gateway, and Frontend).

## 1. Prerequisites
- Docker & Docker Compose installed and running.
- Node.js (v20+) installed.
- PowerShell 7+ (for script execution).

## 2. Start Infrastructure
Start the core components (DBs, Kafka, Redis, Kong, etc.):
```powershell
# From the root of the project
cd infrastructure/docker
docker-compose up -d
```

## 3. Start Microservices
Each service should be started. You can use their respective `docker-compose.yml` files (Development mode).

### [A] Quick Start (Dev Mode)
Run these in separate terminals or in the background:
- **Auth Service**: `cd services/auth-service; docker-compose up -d`
- **Consumption Service**: `cd services/consumption-service; docker-compose up -d`
- **Analytics Service**: `cd services/analytics-service; docker-compose up -d`
- **Alerting Service**: `cd services/alerting-service; docker-compose up -d`
- **Reporting Service**: `cd services/reporting-service; docker-compose up -d`

## 4. Configure API Gateway (Kong)
Once Kong is healthy (check `docker ps`), map the routes:
```powershell
cd infrastructure/docker
./configure_kong.ps1
```

## 5. Run Web Frontend
```powershell
cd apps/web
npm install
npm run dev
```
The app will be available at `http://localhost:5173` (default Vite port).

## 6. (Optional) Run Ingestion Agent
To see real data flowing:
```powershell
cd agent
./nera-agent.ps1
```

---
**Note**: All APIs are routed through the Gateway at `http://localhost:8000`.
