# HRMS Backend API - Java Spring Boot

A comprehensive Human Resource Management System (HRMS) backend built with Java Spring Boot 3+, implementing enterprise-grade features including JWT authentication, role-based access control, and RESTful APIs.

## 🏗️ Architecture

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: PostgreSQL
- **Security**: Spring Security + JWT
- **Documentation**: Swagger/OpenAPI (Springdoc)
- **Message Queue**: RabbitMQ (for async payroll processing)
- **ORM**: Spring Data JPA / Hibernate

## 📋 Project Structure

```
hrms-backend-api/
├── src/main/java/com/company/hrms/
│   ├── config/              # Configuration classes
│   │   ├── SecurityConfig.java
│   │   ├── SwaggerConfig.java
│   │   ├── RabbitMQConfig.java
│   │   └── AsyncConfig.java
│   ├── controller/          # REST Controllers
│   │   └── AuthController.java
│   ├── dto/                 # Data Transfer Objects
│   │   └── auth/           # Authentication DTOs
│   ├── model/              # JPA Entities
│   │   ├── User.java
│   │   ├── Employee.java
│   │   ├── Department.java
│   │   ├── Attendance.java
│   │   ├── LeaveRequest.java
│   │   ├── PayrollRun.java
│   │   ├── PerformanceReview.java
│   │   └── ... (14 entities total)
│   ├── repository/         # JPA Repositories
│   │   ├── UserRepository.java
│   │   ├── EmployeeRepository.java
│   │   └── ... (14 repositories)
│   ├── security/           # Security components
│   │   ├── JwtUtil.java
│   │   └── JwtAuthenticationFilter.java
│   ├── service/            # Business Logic
│   │   ├── AuthService.java
│   │   └── CustomUserDetailsService.java
│   └── HrmsApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── application-dev.properties
└── pom.xml
```

## 🔑 Key Features Implemented

### 1. **Security & Authentication**
- ✅ JWT-based authentication
- ✅ Role-Based Access Control (RBAC)
- ✅ Password encryption (BCrypt)
- ✅ Token refresh mechanism
- ✅ Spring Security configuration

### 2. **Domain Models (Entities)**
- ✅ User & Employee management
- ✅ Department hierarchy
- ✅ Leave management (types, requests, balances)
- ✅ Attendance tracking
- ✅ Payroll processing (runs & payslips)
- ✅ Performance reviews
- ✅ Training/Course management
- ✅ Compensation history
- ✅ Document management

### 3. **Data Access Layer**
- ✅ JPA Repositories for all entities
- ✅ Custom query methods
- ✅ Pagination support

### 4. **Configuration**
- ✅ Database configuration (PostgreSQL)
- ✅ JWT configuration
- ✅ RabbitMQ setup for async processing
- ✅ Swagger/OpenAPI documentation
- ✅ CORS configuration

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- PostgreSQL 12+
- RabbitMQ (optional, for async features)
- Maven 3.8+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd hrms-backend-api
   ```

2. **Configure Database**
   
   Create a PostgreSQL database:
   ```sql
   CREATE DATABASE hrms_db;
   ```

   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/hrms_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

## 📚 API Documentation

Once running, access:

- **Swagger UI**: http://localhost:8080/api/v1/swagger-ui.html
- **API Docs**: http://localhost:8080/api/v1/api-docs

## 🔐 Authentication

### Login Example

```bash
POST /api/v1/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "password123"
}
```

### Using the Token

```bash
GET /api/v1/auth/me
Authorization: Bearer <your-jwt-token>
```

## 🎯 API Endpoints

### Authentication
- `POST /auth/login` - User login
- `POST /auth/refresh` - Refresh access token
- `GET /auth/me` - Get current user
- `PUT /auth/password` - Change password

### Future Endpoints (To be implemented)
- Employee Management
- Leave Management
- Attendance Tracking
- Payroll Processing
- Performance Reviews
- Training & Courses

## 🛠️ Technologies Used

| Component | Technology |
|-----------|------------|
| Core Framework | Spring Boot 3.2.0 |
| Security | Spring Security + JWT |
| Database | PostgreSQL + Spring Data JPA |
| Documentation | Springdoc OpenAPI 2.3.0 |
| Message Queue | Spring AMQP + RabbitMQ |
| DTO Mapping | MapStruct 1.5.5 |
| Code Generation | Lombok 1.18.30 |

## 🔄 Development Status

### ✅ Completed
- Project structure and dependencies
- Security configuration (JWT + Spring Security)
- All domain models/entities (14 entities)
- All repositories (14 repositories)
- Authentication service & controller
- Swagger documentation setup
- Database configuration

### 🚧 To Be Completed
- Remaining service implementations
- Remaining controllers
- DTO mappings
- Exception handling
- Unit tests
- Async processing
- File upload/download

## 🧪 Testing

```bash
mvn test
```

## 📦 Build

```bash
mvn clean package
```

## 📄 License

This project is licensed under the Apache License 2.0

---

**Note**: This is an enterprise-grade HRMS backend with a solid foundation. Core architecture, security, and data models are complete.
