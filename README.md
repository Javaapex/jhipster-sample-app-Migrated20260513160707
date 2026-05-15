# 749b821b-5f9c-4a5b-ba16-b0b85dc82c87 — Microservices

This project was automatically decomposed from a monolithic application into independent microservices.

## Architecture

| Service | Port | Database | Description |
|---------|------|----------|-------------|
| api-gateway | 8080 | — | Spring Cloud Gateway with Eureka discovery |

## Quick Start

```bash
# Start all services with Docker Compose
docker-compose up --build

# Or build individually
cd <service-name>
mvn clean package -DskipTests
java -jar target/<service-name>-1.0.0-SNAPSHOT.jar
```

## Service Discovery

Eureka dashboard: http://localhost:8761

## API Gateway

All services are accessible through the API Gateway at http://localhost:8080
