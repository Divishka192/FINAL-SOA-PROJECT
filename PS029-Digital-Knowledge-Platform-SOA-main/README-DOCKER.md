# Docker deployment

## Architecture

The Docker Compose stack runs PostgreSQL and six Java services:

- `eureka-server` - Netflix Eureka registry on port 8761
- `auth-service` - authentication and JWT issuance on port 8081
- `content-service` - content management on port 8082
- `access-service` - subscriptions and access checks on port 8083
- `usage-service` - sessions, history, and access logs on port 8084
- `api-gateway` - primary host entry point on port 8080
- `postgres` - persistent PostgreSQL database with separate schemas for each JPA service

The services communicate through the `digitalbook-network` Docker bridge network. Eureka clients use `http://eureka-server:8761/eureka/`; database clients use `postgres:5432`. Only PostgreSQL is not published to the host, while Eureka and the API gateway publish ports 8761 and 8080.

## Service dependencies

```text
postgres -> auth-service -> gateway
postgres -> content-service -> gateway
postgres -> access-service -> gateway
postgres -> usage-service -> gateway
eureka-server -> auth/content/access/usage/gateway
```

PostgreSQL stores `auth_db`, `content_db`, `access_db`, and `usage_db`. JPA uses `ddl-auto=update`; existing volume data is preserved.

## Prerequisites

- Docker Desktop or Docker Engine
- Docker Compose v2
- At least 4 GB of RAM for Docker

Verify Docker:

```bash
docker --version
docker compose version
docker info
```

## Environment

Copy the example and set a local secret:

```bash
cp .env.example .env
```

Edit `.env` if required:

- `JAVA_OPTS`: container JVM memory flags
- `SPRING_PROFILES_ACTIVE`: Spring profile name
- `EUREKA_SERVER_URL`: internal Eureka URL
- `DATABASE_USERNAME`: PostgreSQL username
- `DATABASE_PASSWORD`: PostgreSQL password
- `JWT_SECRET`: shared JWT signing secret

Do not commit `.env`. The Compose defaults are development-only.

## Build and run

From this repository root:

```bash
docker compose config
docker compose build
docker compose up -d
docker compose ps
docker compose logs -f
```

One-command startup:

```bash
docker compose up -d --build
```

## Verify

Eureka dashboard:

```text
http://localhost:8761
```

Gateway health:

```bash
curl http://localhost:8080/actuator/health
```

Eureka health:

```bash
curl http://localhost:8761/actuator/health
```

Register a user through the gateway:

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"demo","password":"demo123"}'
```

The exact registration fields follow `RegisterRequest` in the auth service.

List content:

```bash
curl -H "Authorization: Bearer <JWT_TOKEN>" \
  http://localhost:8080/content
```

## Stop, restart, and rebuild

```bash
docker compose stop
docker compose restart
docker compose down
docker compose down -v
docker compose up -d --build
```

Use `docker compose down -v` only to intentionally erase all PostgreSQL data.

## Logs and troubleshooting

```bash
docker compose logs -f eureka-server
docker compose logs -f auth-service
docker compose ps
docker compose exec postgres pg_isready -U digitalbook
docker compose exec postgres psql -U digitalbook -l
```

If a service cannot reach Eureka, confirm it reports `eureka-server:8761/eureka/` in the logs. If registration is missing, wait for the Eureka and service health checks to become healthy, then refresh the dashboard.

On macOS:

```bash
cp .env.example .env
docker compose up -d --build
open http://localhost:8761
open http://localhost:8080/actuator/health
```
