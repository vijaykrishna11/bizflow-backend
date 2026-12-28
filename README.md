<!-- Portfolio visual header: insert at top of README.md, above existing title. Keep existing content below. -->
![BizFlow Backend](docs/assets/banner.svg)

# BizFlow backend

A REST API for a small business to keep track of its employees and the tasks assigned to them. It is written in Java 21 with Spring Boot 3.5 and stores its data in PostgreSQL through Spring Data JPA.

## What it does

- **Employees:** add, list, edit and remove staff records with a name, email, department, role, phone number and status.
- **Tasks:** create tasks with a title, description, priority (LOW, MEDIUM, HIGH), due date, department and the person they are assigned to, then move each one through TODO, IN_PROGRESS and DONE.

## Endpoints

| Method | Path | What it does |
|---|---|---|
| GET | `/api/employees` | List all employees |
| POST | `/api/employees` | Add an employee |
| PUT | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Remove an employee |
| GET | `/api/tasks` | List all tasks |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| PATCH | `/api/tasks/{id}/status?status=DONE` | Change only a task's status |
| DELETE | `/api/tasks/{id}` | Delete a task |

## How it is built

Each resource follows the usual Spring layering: a JPA entity in `model/`, a repository in `repository/`, a service in `service/` and a REST controller in `controller/`. Hibernate creates and updates the tables on startup (`ddl-auto=update`), so no migration step is needed for a local database.

## Running it locally

You need Java 21 and a PostgreSQL database named `bizflow_db`.

```bash
createdb bizflow_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=<your local password>
./mvnw spring-boot:run
```

The API then listens on http://localhost:8080. Spring Boot reads the `SPRING_DATASOURCE_*` environment variables ahead of `application.properties`, so your own credentials stay out of the code.

Try it:

```bash
curl -X POST localhost:8080/api/employees -H 'Content-Type: application/json' \
  -d '{"name":"Ana","email":"ana@example.com","department":"Ops","role":"Lead","status":"ACTIVE"}'
curl localhost:8080/api/employees
```

## Current limits

- There is no sign-in yet. Spring Security is on the classpath, but its auto-configuration is switched off, so every endpoint is open. Adding authentication is the next step before this runs anywhere but a local machine.
- Cross-origin requests are allowed from any origin, which suits a local front end but not a public deployment.
- The only test is Spring's default context-load test, and it needs a running database.
