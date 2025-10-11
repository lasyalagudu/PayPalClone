A secure and scalable backend system inspired by PayPal, built using Spring Boot, JPA, and JWT-based authentication.
## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Tokens)
- Lombok
- H2 / MySQL (configurable)

## Features
- User registration and login
- Password encryption with BCrypt
- JWT token generation and validation
- Role-based access control
- RESTful API design
- Secure endpoints with Spring Security

## Setup Instructions
1. Clone the repository
2. Configure `application.properties` for your database
3. Run the application using your IDE or `mvn spring-boot:run`
4. Use Postman or Swagger to test endpoints

## API Endpoints

### AuthController
- `POST /auth/signup` – Register a new user
- `POST /auth/login` – Authenticate and receive JWT token

### UserController
- `POST /api/users/` – Create user (open endpoint)
- `GET /api/users/{id}` – Get user by ID
- `GET /api/users/all` – Get all users

## Security Overview
- Public access: `/auth/**`, `/api/users/**`
- Protected access: All other endpoints require valid JWT
- JWT contains user role and ID for authorization
- Passwords are hashed using BCrypt

<img width="1838" height="271" alt="Screenshot 2025-10-12 020814" src="https://github.com/user-attachments/assets/4ad9dd1e-ac0f-45c2-948e-4f02716d1bfb" />

