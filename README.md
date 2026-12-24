# Ecommerce Project

An online store built with Spring Boot (backend) and Angular (frontend).

Fake data is already included: 100 products with pictures, 4 categories, users, and sample orders. No database to install. No API keys needed.

## What you need

- Java 17 or newer
- Node 18 or newer

## How to run

**Step 1: Start the backend**

```bash
cd backend
mvnw.cmd spring-boot:run
```

(On Mac/Linux, use `./mvnw spring-boot:run` instead.)

**Step 2: Start the frontend** (open a second terminal)

```bash
cd frontend
npm install
npm start
```

**Step 3: Open the store**

http://localhost:4200

## Login (optional)

- `admin@admin.com` / `admin`
- `davi@davi.com` / `davi`

## What you can do

Browse products, search, filter by category, add items to the cart, log in, and view order history.

## Good to know

- The data resets every time you restart the backend. That is normal.
- API documentation: http://localhost:8080/swagger-ui.html
- To stop the app, press `Ctrl+C` in both terminals.
