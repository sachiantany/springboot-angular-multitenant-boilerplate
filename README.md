# Multi-Tenant SaaS Boilerplate

A production-ready, reusable boilerplate for building multi-tenant SaaS applications with a Spring Boot backend and an Angular frontend.

## What is this project?

This project provides a foundational architecture for building enterprise-level SaaS applications that require tenant isolation. It uses a shared database with a tenant column strategy, JWT-based authentication, and a clean, modular structure that is easy to extend and customize.

## Why does this project exist?

Building a multi-tenant application from scratch can be complex and time-consuming. This boilerplate provides a solid starting point with all the essential features already implemented, allowing developers to focus on building their application's core functionality instead of worrying about the underlying architecture.

## How multi-tenancy works

This boilerplate uses a **shared database with a tenant column strategy**. This means that all tenants' data is stored in the same database, but each table has a `tenant_id` column that is used to isolate the data.

### Tenant Resolution Flow

1.  **Frontend**: The user logs in, and the Angular frontend sends a request to the backend's `/authenticate` endpoint.
2.  **Backend**: The Spring Boot backend authenticates the user, fetches the user's `tenantId` from the database, and generates a JWT. This token includes a custom `tenant_id` claim.
3.  **Frontend**: The frontend stores the JWT in local storage and includes it in the `Authorization` header of all subsequent requests.
4.  **Backend**: A `JwtRequestFilter` extracts the `tenantId` from the JWT and sets it in a `ThreadLocal` variable using `TenantContext`.
5.  **Hibernate**: A custom `TenantFilterAspect` enables a Hibernate filter (`@Filter`) on all repository methods.
6.  **Database**: The Hibernate filter automatically adds a `WHERE tenant_id = ?` clause to all SQL queries, ensuring that only the data for the current tenant is returned.

```mermaid
graph TD
    A[Frontend: User Login] --> B{Backend: /authenticate};
    B --> C[Generate JWT with tenant_id];
    C --> D[Frontend: Store JWT];
    D --> E[Frontend: API Request with JWT];
    E --> F{Backend: JwtRequestFilter};
    F --> G[Set TenantContext];
    G --> H{Hibernate: TenantFilterAspect};
    H --> I[Enable tenantFilter];
    I --> J{Database: Add WHERE tenant_id};
    J --> K[Return Tenant-Specific Data];
```

## How to reuse this boilerplate

1.  **Clone the repository**: `git clone <repository-url>`
2.  **Customize the backend**:
    *   Rename the packages to match your organization's naming conventions.
    *   Configure your database credentials and JWT secret using environment variables.
    *   Create new entities that extend `BaseTenantEntity` to make them tenant-aware.
    *   Create new repositories and controllers to expose your application's functionality.
3.  **Customize the frontend**:
    *   Update the `proxy.conf.json` file to point to your backend's API.
    *   Create new components and services to build your application's user interface.
    *   Customize the styling to match your brand.

## How to set up and run the project

### Backend

1.  Navigate to the `backend` directory: `cd backend`
2.  Create a PostgreSQL database named `saas_boilerplate`.
3.  Set the following environment variables:
    *   `DB_URL=jdbc:postgresql://localhost:5432/saas_boilerplate`
    *   `DB_USERNAME=your-db-username`
    *   `DB_PASSWORD=your-db-password`
    *   `JWT_SECRET=your-jwt-secret`
4.  Run the application: `./mvnw spring-boot:run`

**Note:** For production environments, it is recommended to use a database migration tool like [Flyway](https://flywaydb.org/) or [Liquibase](https://www.liquibase.org/) to manage database schema changes.

### Frontend

1.  Navigate to the `frontend` directory: `cd frontend`
2.  Install the dependencies: `npm install`
3.  Run the application: `npm start`
4.  Open your browser and navigate to `http://localhost:4200`.
