# Invecta Backend

Spring Boot backend for an inventory management project. It provides HTTP endpoints for products, suppliers, customers, users, and orders. The application targets Java 21.

## Build and test

| Task | macOS / Linux | Windows PowerShell |
| --- | --- | --- |
| Compile and package | `./mvnw -DskipTests package` | `.\mvnw.cmd -DskipTests package` |
| Run focused tests without a database | `./mvnw -Dtest=CrudControllerTest,GlobalExceptionHandlerTest,OrderValidationTest test` | `.\mvnw.cmd "-Dtest=CrudControllerTest,GlobalExceptionHandlerTest,OrderValidationTest" test` |
| Run locally | `./mvnw spring-boot:run` | `.\mvnw.cmd spring-boot:run` |

Use JDK 21 (or a later JDK that supports targeting release 21). The Maven Wrapper may download Maven and dependencies on its first run. Run the full suite with the wrapper command `test`. It runs against an isolated in-memory H2 database and does not read or write development, shared, or production data. MySQL and MongoDB deployment behavior still needs to be verified separately.

## Local configuration

Set these variables in your shell before starting the app:

- `INVECTA_DB_URL`: JDBC URL for a dedicated MySQL development database, for example `jdbc:mysql://127.0.0.1:3306/invecta_dev`.
- `INVECTA_DB_USER` and `INVECTA_DB_PASSWORD`: credentials for that development database. Do not commit them.
- `INVECTA_DDL_AUTO`: defaults to `validate`. Prepare the schema first, or explicitly use `update` only on a disposable local database. Bundled SQL scripts are not executed automatically.
- `INVECTA_JWT_KEY`: a Base64-encoded secret with at least 32 random bytes. Keep it outside the repository and use a different key for each environment. Changing this key invalidates older tokens.
- `INVECTA_PORT`: defaults to `8080`. Invecta listens on loopback by default. This branch is intended for local development, not public deployment.
- `SPRING_DATA_MONGODB_URI`: Spring Boot setting if your development setup uses a non-default MongoDB instance.

Once running locally, visit [Swagger UI](http://127.0.0.1:8080/swagger-ui/index.html). Order requests require at least one line item; each line must reference an existing product and have a positive quantity and non-negative price.


## Authentication

Register or log in through the corresponding `/api/auth` endpoints. Use the issued token in the `Authorization: Bearer …` header for API calls. Self-registration creates a standard user. Managing accounts requires an administrator configured by your deployment operator. Swagger documentation remains available on the local instance. Before any public rollout, disable or gate open registration as appropriate and verify the database, roles, HTTPS termination, and secret management in that environment.

To include authentication regressions in the focused tests, add `BearerAuthenticationTest` to the `-Dtest` list.
