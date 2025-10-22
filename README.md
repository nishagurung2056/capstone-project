# Banking Management System (Microservices)

## Tech Stack
- Backend: Spring Boot (Java 17), JPA, Security (JWT placeholder)
- Frontend: React + TypeScript + React Router
- Database: MySQL 8
- Container/Orchestration: Docker Compose (local)

## Getting Started

### 1) Start Infra and Backend Services
```bash
cd infra
# Build images and start MySQL, auth-service, transaction-service
docker compose up -d --build
```
- MySQL: `localhost:3306` (user `root`, password `Lama@2056`)
- Auth Service: `http://localhost:8081`
- Transaction Service: `http://localhost:8082`

### 2) Run Frontend (Dev)
```bash
cd frontend
npm start
```
Open `http://localhost:3000`. Use the Login link to test Auth API.

## Sample APIs
- Auth: `POST http://localhost:8081/api/auth/login`
- Transactions: `GET http://localhost:8082/api/transactions`
- Credit Cards: `GET http://localhost:8083/api/creditcards` (skeleton only; not in compose yet)
- Gift Cards: `GET http://localhost:8084/api/giftcards` (skeleton only)
- Loans: `POST http://localhost:8085/api/loans/apply` (skeleton only)
- Lockers: `GET http://localhost:8086/api/lockers` (skeleton only)

## Notes
- The Auth login endpoint returns a placeholder token for now.
- Each service has its own `application.yml` and can be containerized similarly to auth/transaction.
- Extend `infra/docker-compose.yml` to add more services as they mature.
