# Bank Service Multi-Connector (Secured)

This project is a practical implementation (TP) of securing a Spring Boot application using Spring Security and JWT (JSON Web Token). It builds upon a multi-connector banking service that exposes REST, gRPC, and SOAP endpoints.

## Objectives

- Secure APIs using Stateless Authentication (JWT).
- Implement Role-Based Access Control (RBAC).
- Manage Users, Roles, and Permissions in a database.
- Secure specific endpoints based on User Roles (e.g., `ROLE_AGENT_GUICHET`, `ROLE_CLIENT`).

## Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security 6**
- **JJWT 0.9.1** (JWT Management)
- **Spring Data JPA** & **H2 Database**
- **Maven**

## Security Architecture

The application implements a custom Security Filter Chain:

1. **JwtUtils**: Component to generate and validate JWT tokens.
2. **AuthTokenFilter**: A `OncePerRequestFilter` that intercepts requests, validates the JWT, and sets the security context.
3. **UserServiceImpl**: Implements `UserDetailsService` to load users and roles from the database.
4. **Database Model**:
    - `User`: Extended with security credentials and a `ManyToMany` relationship to Roles.
    - `Role`: Represents a user role (e.g., `ROLE_ADMIN`).
    - `Permission`: Granular authorities linked to roles.

## Installation & Running

### Prerequisites

- JDK 17 or higher
- Maven 3.8+

### Build and Run

To build and start the application:

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on port `8080`.

## Testing

### H2 Console

Access the in-memory database at `http://localhost:8080/h2`.

- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User**: `sa`
- **Password**: (empty)

### Default Users

The application seeds the following users on startup:

| Username | Password | Roles |
|----------|----------|-------|
| `agentguichet` | `agentguichet` | `ROLE_AGENT_GUICHET` |
| `agentguichet2` | `agentguichet2` | `ROLE_AGENT_GUICHET_GET` (Read Only) |
| `client` | `client` | `ROLE_CLIENT` |
| `admin` | `admin` | `ROLE_AGENT_GUICHET`, `ROLE_CLIENT` |

### API Usage

1. **Authenticate**:
    Send a POST request to `/auth/signin` to get a Token.

    ```json
    {
      "username": "agentguichet",
      "password": "agentguichet"
    }
    ```

2. **Access Secured Endpoints**:
    Include the token in the `Authorization` header of subsequent requests:

    ```
    Authorization: Bearer <YOUR_JWT_TOKEN>
    ```

## GitHub Instructions

To push this project to GitHub, follow these steps in your terminal inside the project directory:

1. **Initialize Git** (if not already done):

    ```bash
    git init
    ```

2. **Check `.gitignore`**:
    Ensure you have a `.gitignore` file to exclude build artifacts (like `target/`, `.idea/`, etc.).

3. **Add files to staging**:

    ```bash
    git add .
    ```

4. **Commit changes**:

    ```bash
    git commit -m "Initial commit: Secure Bank Service with JWT"
    ```

5. **Create a Repository on GitHub**:
    - Log in to GitHub.
    - Click **New Repository**.
    - Give it a name (e.g., `bank-service-security-tp`).
    - Do *not* initialize with README or .gitignore (since you have them locally).

6. **Link and Push**:
    Copy the repository URL provided by GitHub (e.g., `https://github.com/your-username/repo-name.git`) and run:

    ```bash
    git remote add origin https://github.com/your-username/repo-name.git
    git branch -M main
    git push -u origin main
    ```
