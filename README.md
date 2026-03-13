# Claims Management Spring Boot API


A simple REST API for managing insurance claims, built with Spring Boot. It supports claim submission, status updates, duplicate detection, and audit logging.

## 🚀 Features

- ✅ Submit new claims
- 📋 Retrieve claims by customer ID
- 🔄 Update claim statuses (SUBMITTED, APPROVED, DENIED)
- 🔍 Automatic duplicate claim detection
- 📊 Audit logging for all operations
- 📖 OpenAPI/Swagger documentation
- 🐳 Docker support
- 🗄️ H2 in-memory database for development

## 🛠️ Technologies Used

- **Framework**: Spring Boot 3.2.5
- **Language**: Java 17
- **Database**: H2 (in-memory for development/testing)
- **ORM**: Hibernate JPA
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test
- **Documentation**: OpenAPI 3.0 (Swagger)

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (optional, for containerized deployment)

## 🏃‍♂️ Run Locally

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd claims-management-springboot
   ```

2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

3. Access the application:
   - API Base URL: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:claimsdb`
     - Username: `sa`
     - Password: (leave blank)

## 🏗️ Build JAR

```bash
mvn clean package
java -jar target/Claims-Management-by-Kishore-Kumar-0.0.1-SNAPSHOT.jar
```

## 🐳 Docker

Build and run with Docker:

```bash
docker build -t claims-app .
docker run -p 8080:8080 claims-app
```

## 📚 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/claims` | Submit a new claim |
| GET | `/claims/customer/{customerId}` | Get claims for a specific customer |
| PUT | `/claims/{id}/status` | Update claim status |
| GET | `/claims/duplicates` | Get all duplicate claims |

### Example Requests

#### Submit Claim
```bash
POST /claims
Content-Type: application/json

{
  "customerId": "CUST100",
  "description": "Car accident",
  "amount": 1200.0
}
```

#### Get Customer Claims
```bash
GET /claims/customer/CUST100
```

#### Update Claim Status
```bash
PUT /claims/1/status
Content-Type: application/json

{
  "status": "APPROVED"
}
```

#### Get Duplicate Claims
```bash
GET /claims/duplicates
```

## 🧪 Testing

Run the tests:
```bash
mvn test
```

The application includes integration tests that cover all API endpoints and verify duplicate detection.

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/claims/
│   │   ├── ClaimsApplication.java
│   │   ├── controller/ClaimController.java
│   │   ├── model/
│   │   │   ├── Claim.java
│   │   │   ├── ClaimStatus.java
│   │   │   └── AuditLog.java
│   │   ├── repository/
│   │   │   ├── ClaimRepository.java
│   │   │   └── AuditRepository.java
│   │   └── service/ClaimService.java
│   └── resources/application.yml
└── test/
    └── java/com/example/claims/ClaimControllerTest.java
```

