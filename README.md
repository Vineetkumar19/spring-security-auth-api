# Spring Security Authentication & Authorization API

A Spring Boot REST API demonstrating user registration, password encryption, authentication, JWT-based authentication, and role-based authorization using Spring Security, JPA, and MySQL.

## Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT
- BCrypt
- Maven
- Jakarta Validation

## Main Features

- User registration
- Secure password hashing using BCrypt
- User login
- JWT token generation
- JWT token validation
- Role-based authorization
- ADMIN role handling
- Protected API endpoints
- Custom authentication and authorization flow
- JPA/MySQL database integration
- DTOs for login and registration responses
- Custom exception handling

## API Endpoints

### User Registration

POST /api/users/register

Creates a new user.

The password is encrypted using BCrypt before being stored in the database.

### Login

POST /api/auth/login

Authenticates a user using email and password.

On successful authentication, the API generates a JWT containing the user's email and role.

### Home

GET /api/home

Accepts the JWT through the Authorization header.

Example:

Authorization: Bearer <JWT_TOKEN>

The token is validated before returning the authenticated user's information.

### Admin

GET /api/admin

Requires a valid JWT and ADMIN role.

If the user does not have the ADMIN role, access is denied.

## Authentication Flow

1. User registers.
2. Password is encrypted using BCrypt.
3. User logs in using email and password.
4. Password is checked against the encrypted password.
5. A JWT is generated after successful login.
6. JWT contains the user's email and role.
7. Client sends the JWT with protected requests.
8. JWT is validated.
9. User information and role are extracted from the token.
10. Access is granted or denied based on the authorization logic.

## JWT

JWT is used for stateless authentication.

The token contains information such as:

- User email
- User role
- Token expiration

The application provides utility methods for:

- Generating JWT
- Extracting email
- Extracting role
- Validating the token

## Roles

The application supports role-based access, including:

- USER
- ADMIN

ADMIN-only functionality is checked using the role stored in the JWT.

## Security

- Passwords are never stored as plain text.
- BCrypt is used for password hashing.
- JWT is used for authentication.
- User roles are included in the JWT.
- Protected endpoints validate the JWT before allowing access.
- ADMIN access is checked separately.

  ## Important Concepts Learned

- Spring Security
- Authentication vs Authorization
- BCrypt password hashing
- PasswordEncoder
- JWT
- JWT claims
- JWT validation
- Role-based authorization
- Security configuration
- Authentication flow
- JPA and Hibernate
- Repository pattern
- Service layer
- DTOs
- Custom exceptions
- REST API development

## Configuration

Set these environment variables before running (never write them into the code):

- `DB_PASSWORD`: your MySQL password
- `JWT_SECRET`: any random string of at least 32 characters
