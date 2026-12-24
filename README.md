# Ecommerce Project (Spring Boot + Angular)

Full-stack online store: product catalog, categories, search, pagination, shopping cart, form validation, JWT authentication, order history, and Stripe **sandbox** checkout.

## Demo video

https://user-images.githubusercontent.com/107776531/210157428-27683ea2-275d-45e7-9d49-af22bb618a83.mp4

## Technologies

- Angular 15 (with SSR support), TypeScript, SASS, Bootstrap
- Spring Boot 3.0.1, Spring Security + JWT, Spring Data JPA, Flyway
- Databases: **H2 in-memory (default for local demo)** and **MySQL 8 (Docker / persistent profile)**
- Stripe test mode only (`sk_test_` / `pk_test_`)
- Springdoc OpenAPI (Swagger UI)

## Option 1: local demo with in-memory H2 (no secrets, no Docker)

Requires Java 17+ and Node 18+.

```bash
cd backend
./mvnw spring-boot:run          # or mvnw.cmd spring-boot:run on Windows
```

```bash
cd frontend
npm install
npm start
```

Open http://localhost:4200. The backend runs on http://localhost:8080 with an
in-memory H2 database seeded by Flyway (categories, products, countries/states,
users, roles, and sample orders). **Data is reset every time the backend restarts.**

Useful URLs:
- Storefront: http://localhost:4200
- API/Swagger UI: http://localhost:8080/swagger-ui.html
- H2 console: http://localhost:8080/h2 (JDBC URL `jdbc:h2:mem:eshop_db`, user `sa`, empty password)

Demo accounts: `admin@admin.com` / `admin` and `davi@davi.com` / `davi`.

For a local JWT secret, set `JWT_SECRET` (Base64-encoded, at least 32 bytes, e.g. `openssl rand -base64 32`).
Without it the H2 profile generates a random ephemeral key on startup so the demo works out of the box.

## Option 2: Docker Compose with MySQL (persistent)

```bash
cp .env.example .env
# edit .env: set MYSQL_ROOT_PASSWORD and JWT_SECRET (openssl rand -base64 32)
docker compose up --build
```

Open http://localhost:4200. Services:
- Frontend (nginx): http://localhost:4200, proxies `/api` to the backend container
- Backend (MySQL profile): http://localhost:8091
- MySQL 8: localhost:3316, database `eshop_db`, volume `./db`

To run the backend directly against a local MySQL instead of Docker:

```bash
SPRING_PROFILES_ACTIVE=mysql MYSQL_URL="jdbc:mysql://localhost:3306/eshop_db?useSSL=false&allowPublicKeyRetrieval=true" \
MYSQL_USERNAME=root MYSQL_PASSWORD=... JWT_SECRET=... ./mvnw spring-boot:run
```

`JWT_SECRET` is **required** in the `mysql` profile; startup fails if it is missing.

## Environment variables

| Variable | Used by | Description |
| --- | --- | --- |
| `SPRING_PROFILES_ACTIVE` | backend | `h2` (default) or `mysql` |
| `JWT_SECRET` | backend | Base64 secret, >= 32 bytes; required for `mysql`, ephemeral in `h2` |
| `JWT_DURATION` | backend | Token lifetime in ms (default `8640000`) |
| `MYSQL_URL`, `MYSQL_USERNAME`, `MYSQL_PASSWORD` | backend | MySQL connection for `mysql` profile |
| `STRIPE_SECRET_KEY` | backend | Optional sandbox secret key (`sk_test_...`) |
| `STRIPE_PUBLISHABLE_KEY` | frontend Docker build / `src/assets/env.js` | Optional sandbox publishable key (`pk_test_...`) |
| `ALLOW_URL` | backend | Allowed CORS origin (default `http://localhost:4200`) |
| `PORT` | backend | Server port (default `8080`) |
| `MYSQL_ROOT_PASSWORD` | docker-compose | MySQL root password |

No API keys or secrets are committed. Copy `frontend/src/assets/env.js` (shipped with an empty
publishable key) and set `stripePublishableKey` to your sandbox `pk_test_...` key for local
checkout; in Docker set `STRIPE_PUBLISHABLE_KEY` in `.env`.

## Stripe sandbox-only policy

Live Stripe keys are rejected everywhere:
- Backend `StripeConfig` fails at startup unless `STRIPE_SECRET_KEY` starts with `sk_test_`.
- Frontend `getSandboxPublishableKey` and the Docker build reject anything except `pk_test_`.

Both keys are optional: the catalog, cart, login, and order-history flows work without them,
and checkout displays a clear configuration message. With sandbox keys configured, use Stripe's
test card `4242 4242 4242 4242` with any future expiry date and CVC.

## Database migrations

Flyway migrations live under `backend/src/main/resources/db/migration/`:
- `common/` — schema and seed data compatible with both H2 and MySQL (`V1`–`V8`)
- `h2/V9__...` — sample orders plus H2 identity sequence sync
- `mysql/V9__...` — sample orders without H2-specific statements

## Tests

```bash
cd backend && ./mvnw test
cd frontend && npm test
```

## Contributing

Fork the repository and submit a pull request with your changes.
