# SoccMan ? Sales Operations Control Center

Mini ERP with a Spring Boot backend and an Angular frontend.

## Repository structure

- `backend/`: Java 21, Spring Boot, Maven, backend tests.
- `frontend/`: Angular, frontend dependencies and build configuration.
- `docs/`: business requirements, workflows, data model, wireframes and UI specifications.
- `.github/workflows/`: CI for both applications.

## Backend

Prerequisites: JDK 21 and Maven.

```sh
cd backend
mvn spring-boot:run
```

Run tests and generate coverage:

```sh
cd backend
mvn clean verify
```

From the repository root, use `mvn -f backend/pom.xml clean verify`.
Reports are written to `backend/target/surefire-reports/` and `backend/target/site/jacoco/`.

Backend packages are grouped by business feature (`operations`, `orders`, `crm`,
`cashflow`, `dashboard`). Within each feature:

- `domain`: business models and policies, independent of Spring and infrastructure.
- `application`: use cases and repository ports, independent of infrastructure.
- `infrastructure`: HTTP controllers, persistence adapters and Spring configuration.

Create layers only when they have implementation content. Shared cross-feature types
belong in `shared`; feature-specific policies stay in their owning feature.
Tests mirror the backend packages. Architecture tests live in `architecture`.

## Frontend

Use a Node.js version supported by the Angular version in `frontend/package.json`.
CI uses Node.js 22.22.3.

```sh
cd frontend
npm ci
npm start
```

Production build:

```sh
cd frontend
npm run build
```

From the repository root, use `npm --prefix frontend run build`.
Build output is written to `frontend/dist/`.
`frontend/.env.example` documents configuration keys; environment modules live in
`frontend/src/environments/`.

Frontend code is grouped into `features/`, application-wide services and state in
`core/`, and reusable UI or state in `shared/`. Feature-specific state stays within
its feature. `layout/` is reserved for the shared application shell.
