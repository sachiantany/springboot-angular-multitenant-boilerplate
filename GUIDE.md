# Step-by-Step Guide to Building a Multi-Tenant SaaS Boilerplate

This guide provides a detailed, step-by-step walkthrough of how to build the multi-tenant SaaS boilerplate from scratch.

## Backend (Spring Boot)

### 1. Initialize the Project

1.  Go to [start.spring.io](https://start.spring.io).
2.  Select the following options:
    *   **Project**: Maven Project
    *   **Language**: Java
    *   **Spring Boot**: 3.1.5 (or your preferred version)
    *   **Group**: com.example
    *   **Artifact**: saas-boilerplate
    *   **Packaging**: Jar
    *   **Java**: 17
3.  Add the following dependencies:
    *   Spring Web
    *   Spring Data JPA
    *   Spring Security
    *   PostgreSQL Driver
    *   Lombok
4.  Click **Generate** to download the project.

### 2. Add Dependencies

Open the `pom.xml` file and add the following dependencies for JWT support:

```xml
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.11.5</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.11.5</version>
    <scope>runtime</scope>
</dependency>
```

### 3. Configure the Application

Update the `src/main/resources/application.properties` file with the following configuration:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.default_schema=public

jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
```

### 4. Create the Core Entities

1.  Create the `BaseTenantEntity` with the `@FilterDef` and `@Filter` annotations.
2.  Create the `Tenant`, `User`, and `Product` entities.

### 5. Implement Multi-Tenancy

1.  Create the `TenantContext` to store the current tenant ID.
2.  Create the `TenantFilterAspect` to enable the `tenantFilter` on all repository methods.

### 6. Implement Security

1.  Create the `JwtTokenProvider` to generate and validate JWTs.
2.  Create the `UserRepository` to load user data from the database.
3.  Create the `CustomUserDetailsService` to load user-specific data.
4.  Create the `JwtAuthenticationEntryPoint` to handle unauthorized requests.
5.  Create the `JwtRequestFilter` to intercept requests, validate the JWT, and set the tenant ID in the `TenantContext`.
6.  Create the `WebSecurityConfig` to configure Spring Security.
7.  Create the `AuthenticationController` to handle login requests.

### 7. Create a Sample Tenant-Aware Resource

1.  Create the `ProductRepository`.
2.  Create the `ProductController` with tenant-safe CRUD endpoints.

## Frontend (Angular)

### 1. Initialize the Project

1.  Install the Angular CLI: `npm install -g @angular/cli`
2.  Create a new Angular project: `ng new frontend --routing --style css`

### 2. Create the Folder Structure

Create the `core`, `features`, and `shared` folders as described in the `README.md`.

### 3. Implement Authentication

1.  Create the `AuthService` to handle login and logout.
2.  Create the `AuthGuard` to protect routes.
3.  Create the `JwtInterceptor` to attach the JWT to requests.

### 4. Create the Components

1.  Create the `LoginComponent` with a login form.
2.  Create the `DashboardComponent` as a landing page for authenticated users.

### 5. Configure the Application

1.  Update the `app.routes.ts` file with the login and dashboard routes.
2.  Update the `app.config.ts` file to provide the `HttpClientModule` and `JwtInterceptor`.
3.  Update the `package.json` file with the correct Angular versions (`~17.3.0`).

## Running the Application

Follow the instructions in the `README.md` to run the backend and frontend servers.
