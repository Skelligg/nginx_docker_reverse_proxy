# Michael Lukyanov Infrastructure 3 Project

This project sets up a multi-container environment using Docker Compose, 
combining a Spring Boot backend, a C++ web application, a PostgreSQL database 
and an Nginx reverse proxy. It's designed to run locally with SSL and reverse 
proxy routing using a DuckDNS domain pointing to localhost.

---
## 🌐 Project Structure

```
project-infra3-ml/
│
├── cppApp/
│ ├── Dockerfile
│ ├── main.cpp
│ └── crow_all.h
│
├── springBootApp/ 
│ ├── Dockerfile
│ └── (Gradle/Java source files)
│
├── nginx/ 
│ ├── templates/
│ │ └── revproxy.conf.template
│ └── certs/ # SSL certificates from Let's Encrypt or self-signed
│
├── .env 
├── docker-compose.yml 
└── README.md
```

## Services

### 1. `ml_app` – Spring Boot Service
- Runs a RESTful API built with Spring Boot.
- Connects to `ml_db` (PostgreSQL).
- Routed via Nginx under `/`.

### 2. `ml_cpp_ireland` – C++ REST Service
- A lightweight API built using [Crow](https://github.com/CrowCpp/Crow).
- Compiled using `gcc` and linked with Boost and Asio.
- Routed via Nginx under `/ireland`.

### 3. `ml_db` – PostgreSQL Database
- Stores data for the Spring Boot application.
- Data is persisted in a named volume `pgdata`.

### 4. `ml_revproxy` – Nginx Reverse Proxy
- Routes incoming requests to `/` and `/ireland` to the correct backend.
- Supports HTTPS via Let's Encrypt certificates in `nginx/certs/`.

---

## Getting Started

### Prerequisites
- Docker Desktop (macOS/Windows/Linux)
- A DuckDNS domain (pointed to `127.0.0.1` locally)
- `.env` file configured with:

```env
DB_URL=jdbc:postgresql://ml_db:5432/mydb
DB_USER=spring
DB_PASS=spring
SUBDOMAIN=project-infra3-ml
```

## Build and Run
```
docker-compose up --build
```