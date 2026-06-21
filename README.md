# Campus Event Registration System

A comprehensive Full-Stack application based on Microservices Architecture using Spring Boot, Spring Cloud, and Angular.

## Architecture Explanation

This system follows a standard Microservices design:
1. **API Gateway (Port 8080)**: Single entry point for all frontend requests. It handles routing to specific services and performs JWT-based Authentication filtering.
2. **Eureka Server (Port 8761)**: Service discovery registry. All microservices register themselves here.
3. **Auth Service (Port 8081)**: Manages User Registration, Login, and JWT Token generation using Spring Security and BCrypt.
4. **Event Service (Port 8082)**: Manages CRUD operations for events (accessible by Admins/Organizers).
5. **Registration Service (Port 8083)**: Allows students to register for events, tracks participants. Communicates asynchronously with the Notification Service.
6. **Notification Service (Port 8084)**: Asynchronously simulates sending confirmation emails to users.

Each microservice has its own dedicated MySQL Database to ensure the "database per service" pattern.

## Database Setup

Run the provided SQL script (`init-scripts/init.sql`) or use the `docker-compose.yml` to spin up a MySQL instance with the 4 required databases automatically:
- `campus_auth_db`
- `campus_event_db`
- `campus_registration_db`
- `campus_notification_db`

To run with Docker:
```bash
docker-compose up -d
```

## How to Run Backend

1. **Pre-requisites**: Java 17, Maven, MySQL Server running on `localhost:3306` with credentials `root` / `root`.
2. **Build everything**: Run `mvn clean install` in the root directory.
3. **Run Services in Order**:
   - Start `eureka-server`
   - Start `api-gateway`
   - Start `auth-service`
   - Start `event-service`
   - Start `registration-service`
   - Start `notification-service`
   
*(In Eclipse/STS, simply run each `*Application.java` file as a Java/Spring Boot App)*

## How to Run Frontend (Angular)

1. **Pre-requisites**: Node.js and Angular CLI.
2. Navigate to the `campus-frontend` directory.
3. Run `npm install` to install dependencies (Bootstrap, jwt-decode).
4. Run `ng serve` or `npm start`.
5. Access the application at `http://localhost:4200`.

## API Gateway Routes

- Auth Service: `/api/v1/auth/**`
- Event Service: `/api/v1/events/**`
- Registration Service: `/api/v1/registrations/**`
- Notification Service: `/api/v1/notifications/**`

## Testing Steps

- **Unit Tests**: Run `mvn test` in the parent directory. JaCoCo is configured to generate coverage reports in `target/site/jacoco`.
- **SonarQube**: If you have a SonarQube server running, use `mvn sonar:sonar` to analyze the code.
- **Swagger**: After running the backend, Swagger UI is available at `http://localhost:<PORT>/swagger-ui.html` for each individual microservice.

## Default Roles
- `STUDENT`: Can view events and register.
- `ORGANIZER`: Can create and manage events, view participants.
- `ADMIN`: Has overarching permissions.
