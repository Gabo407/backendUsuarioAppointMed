# AppointMed Backend (backendUsuario)

This is the Spring Boot backend for the AppointMedV1 Android application.

## Prerequisites
- Java 17
- Maven (installed globally, as `mvnw` is not present)
- MySQL Database

## Configuration
Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/appointmed_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

## Running the Application
```bash
mvn spring-boot:run
```

## API Endpoints
- **Auth**: `/api/auth/login`, `/api/auth/register`
- **Users**: `/api/usuarios`, `/api/usuarios/{correo}`
- **Appointments**: `/api/citas`, `/api/citas/usuario/{correo}`
