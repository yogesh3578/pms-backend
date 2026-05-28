<div align="center">

<img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring_Boot-3.3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white"/>
<img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white"/>
<img src="https://img.shields.io/badge/JWT-Auth-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white"/>
<img src="https://img.shields.io/badge/Deploy-Railway-0B0D0E?style=for-the-badge&logo=railway&logoColor=white"/>

# 🏢 Property Management System — Backend

> Enterprise-grade REST API for managing properties, tenants, payments, and maintenance requests.
> Built with Spring Boot 3, JWT authentication, and role-based access control.

[Live API](https://your-api.up.railway.app) · [Frontend Repo](https://github.com/yourusername/pms-frontend) · [Report Bug](https://github.com/yourusername/pms-backend/issues)

</div>

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Getting Started](#-getting-started)
- [Environment Variables](#-environment-variables)
- [API Reference](#-api-reference)
- [Deployment](#-deployment)
- [Roadmap](#-roadmap)

---

## ✨ Features

- 🔐 **JWT Authentication** — Stateless auth with BCrypt password hashing and role-based access
- 🏠 **Property CRUD** — Full create, read, update, delete with pagination and search
- 👥 **Tenant Management** — Lease assignments, expiry tracking, and tenant profiles
- 💳 **Payment Tracking** — Rent collection records and payment history
- 🔧 **Maintenance Requests** — Ticket creation, priority levels, and status updates
- 📊 **Dashboard Aggregation** — Combined stats across properties, tenants, and payments
- 🛡️ **RBAC** — Four roles: `ADMIN`, `OWNER`, `TENANT`, `STAFF`
- 🌐 **CORS configured** — Ready for Vercel-hosted Angular frontend
- 📄 **Structured error responses** — Consistent JSON error format across all endpoints

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.3 |
| Security | Spring Security + JJWT 0.12.6 |
| Database | MySQL 8.0 |
| ORM | Spring Data JPA + Hibernate |
| Build | Maven |
| Deploy | Railway |
| Utilities | Lombok, Bean Validation |

---

## 🏗 Architecture

```
src/main/java/com/pms/
│
├── config/
│   ├── SecurityConfig.java         # JWT filter chain, CORS, RBAC rules
│   └── GlobalExceptionHandler.java # Structured error responses
│
├── security/
│   ├── JwtUtil.java                # Token generation & validation (JJWT 0.12.x)
│   └── JwtFilter.java             # OncePerRequestFilter — sets SecurityContext
│
├── entity/
│   ├── User.java                   # Users with roles (ADMIN/OWNER/TENANT/STAFF)
│   ├── Property.java               # Property listings
│   ├── Tenant.java                 # Tenant profiles & lease info
│   ├── Payment.java                # Rent payment records
│   └── MaintenanceRequest.java     # Maintenance tickets
│
├── dto/                            # Request/Response DTOs (no entity exposure)
├── repository/                     # Spring Data JPA repositories
├── service/                        # Business logic layer
└── controller/                     # REST controllers
```

### Request Flow

```
Client Request
     │
     ▼
JwtFilter (OncePerRequestFilter)
     │  extracts Bearer token
     │  validates signature + expiry
     │  sets SecurityContextHolder
     ▼
SecurityFilterChain
     │  checks permitAll / hasRole
     ▼
Controller → Service → Repository → Database
     │
     ▼
JSON Response (DTO)
```

---

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8.0+

### 1. Clone the repository

```bash
git clone https://github.com/yourusername/pms-backend.git
cd pms-backend
```

### 2. Configure environment variables

Copy `.env.example` to `.env` and fill in your values:

```env
DATABASE_URL=jdbc:mysql://localhost:3306/pms_db
DB_USERNAME=root
DB_PASSWORD=yourpassword
JWT_SECRET=your-minimum-32-character-secret-key-here
JWT_EXPIRATION_MS=86400000
ALLOWED_ORIGINS=http://localhost:4200
```

> ⚠️ **Never commit `.env` to Git.** It's already in `.gitignore`.

### 3. Run the application

```bash
mvn spring-boot:run
```

App starts at `http://localhost:8080`

### 4. Test the API

```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Alice Admin","email":"alice@pms.com","password":"secret123","role":"ADMIN"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"alice@pms.com","password":"secret123"}'

# Protected route
curl http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer <your_token>"
```

---

## 🔑 Environment Variables

| Variable | Description | Default |
|---|---|---|
| `DATABASE_URL` | JDBC connection URL | `jdbc:mysql://localhost:3306/pms_db` |
| `DB_USERNAME` | Database username | `root` |
| `DB_PASSWORD` | Database password | — |
| `JWT_SECRET` | HS256 signing key (min 32 chars) | — |
| `JWT_EXPIRATION_MS` | Token expiry in milliseconds | `86400000` (24h) |
| `ALLOWED_ORIGINS` | Comma-separated CORS origins | `http://localhost:4200` |
| `JPA_DDL_AUTO` | Hibernate DDL strategy | `update` |

---

## 📡 API Reference

### Auth

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| `POST` | `/api/auth/register` | ❌ Public | Register new user |
| `POST` | `/api/auth/login` | ❌ Public | Login, returns JWT |
| `GET` | `/api/auth/me` | ✅ Bearer | Get current user email |

### Register — Request Body

```json
{
  "fullName": "Alice Admin",
  "email": "alice@pms.com",
  "password": "secret123",
  "role": "ADMIN"
}
```

> Roles: `ADMIN` · `OWNER` · `TENANT` · `STAFF`

### Auth Response

```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400,
  "user": {
    "id": 1,
    "email": "alice@pms.com",
    "fullName": "Alice Admin",
    "role": "ADMIN"
  }
}
```

### Error Response

```json
{
  "status": 400,
  "error": "Validation failed",
  "message": "One or more fields are invalid",
  "timestamp": "2025-01-15T10:30:00",
  "fieldErrors": {
    "email": "Invalid email format",
    "password": "Password must be at least 8 characters"
  }
}
```

---

## 🌍 Deployment

### Railway

1. Push this repo to GitHub
2. Go to [railway.app](https://railway.app) → **New Project** → **Deploy from GitHub**
3. Select this repository
4. Add environment variables under the **Variables** tab
5. Railway auto-detects Maven and deploys

Your API will be live at `https://pms-backend-production.up.railway.app`

---

## 🗺 Roadmap

- [x] JWT Authentication (register / login)
- [x] Role-based access control
- [x] Global exception handling
- [ ] Property CRUD with pagination
- [ ] Tenant management & lease tracking
- [ ] Payment records & history
- [ ] Maintenance request tickets
- [ ] File upload (property images)
- [ ] WebSocket real-time notifications
- [ ] Dashboard aggregation endpoint
- [ ] Unit & integration tests

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/property-crud`
3. Commit: `git commit -m 'feat: add property CRUD endpoints'`
4. Push: `git push origin feature/property-crud`
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License.

---

<div align="center">
Built with ☕ and Spring Boot
</div>