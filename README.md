# Employee Leave Management System

A backend REST API for managing employee leave requests built using Spring Boot.

## Features

- User Registration
- User Login
- JWT Authentication
- MySQL Database Integration
- Global Exception Handling
- REST APIs
- Spring Security
- Password Encryption using BCrypt

## Tech Stack

- Java 23
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT
- Maven
- Docker
- Postman

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── security
 ├── config
 ├── exception
 └── util
```

## Getting Started

### Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

### Open the project

```bash
cd Emp_leave_management
```

### Configure MySQL

Update the database details in:

```
application.properties
```

### Run the project

```bash
mvn spring-boot:run
```

## Authentication

The project uses JWT authentication.

Protected endpoints require:

```
Authorization: Bearer <JWT_TOKEN>
```

## API Testing

Use Postman to test:

- Register User
- Login

## Future Improvements

- Refresh Token
- Swagger Documentation
- Email Notifications
- Docker Compose
- Unit Testing (JUnit & Mockito)

## Author

Siddharth Mishra
