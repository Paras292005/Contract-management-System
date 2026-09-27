# Contract Management System

A backend REST API for managing contracts, users, authentication, contract status, search, pagination, sorting and analytics.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Spring Security
- JWT Authentication
- Maven
- Swagger / OpenAPI
- Postman
- Eclipse IDE

## ✨ Features

### Contract Management

- Create Contract
- Get All Contracts
- Get Contract By ID
- Update Contract
- Delete Contract
- Search Contract by Title
- Search Contract by Party Name
- Search Contract by Status
- Pagination
- Sorting
- Upcoming Expiring Contracts
- Contract Analytics

### Authentication & Authorization

- User Registration
- User Login
- BCrypt Password Encryption
- JWT Authentication
- Role-Based Authorization
- USER role
- ADMIN role
- Custom 401 Unauthorized Response
- Custom 403 Access Denied Response
- Invalid / Expired JWT Handling

## 📁 Project Structure

```text
src/main/java/com/cms
│
├── config
│   ├── CustomAccessDeniedHandler
│   ├── CustomAuthenticationEntryPoint
│   ├── JwtAuthenticationFilter
│   ├── OpenApiConfig
│   └── SecurityConfig
│
├── controller
│   ├── AuthController
│   └── ContractController
│
├── dto
│   ├── AuthResponse
│   ├── ContractAnalyticsResponse
│   ├── ContractRequest
│   ├── ContractResponse
│   ├── LoginRequest
│   └── RegisterRequest
│
├── entity
│   ├── AppUser
│   └── Contract
│
├── enums
│   └── ContractStatus
│
├── exception
│   ├── GlobalExceptionHandler
│   └── ResourceNotFoundException
│
├── repository
│   ├── AppUserRepository
│   └── ContractRepository
│
├── service
│   ├── AuthService
│   ├── ContractService
│   └── JwtService
│
└── serviceimpl
    ├── AuthServiceImpl
    ├── ContractServiceImpl
    └── JwtServiceImpl
