# InventoryHub-API

> A beginner-level Product Inventory Management REST API built with Java and Spring Boot.

A simple backend REST API that lets you manage products in an inventory system. You can create, view, update, and delete products, search by name, and filter by category or status. Built to practice core backend development concepts using Java, Spring Boot, and JPA.

---

## Table of Contents

01. [Project Description](#01-project-description)
02. [Features](#02-features)
03. [Technologies Used](#03-technologies-used)
04. [Project Structure](#04-project-structure)
05. [API Endpoints](#05-api-endpoints)
06. [Sample API Responses](#06-sample-api-responses)
07. [Database Schema](#07-database-schema)
08. [How to Run the Project](#08-how-to-run-the-project)
09. [Testing the Project](#09-testing-the-project)
10. [Learning Objectives](#10-learning-objectives)
11. [Author](#11-author)

---

## 01. Project Description

InventoryHub-API is a backend REST API for managing a product inventory. It exposes HTTP endpoints that allow you to perform full CRUD operations on products — create, read, update, and delete — along with search and filter capabilities.

This project was built as a learning exercise to understand how backend systems work. It covers REST API design, layered architecture, database integration with JPA, input validation, and exception handling — all using Java and Spring Boot.

There is no frontend. The API is consumed and tested directly using Postman.

**What it demonstrates:**
- How to build a REST API from scratch using Spring Boot
- How the Controller → Service → Repository → Database flow works
- How to validate incoming data and handle errors properly
- How to structure a backend project using clean layered architecture

---

## 02. Features

### Core Features
- Create a new product with full details
- Retrieve all products in the inventory
- Retrieve a single product by its ID
- Update an existing product's information
- Delete a product from the inventory

### Product Fields
- Product name, description, price, and quantity
- Category and supplier name
- Status tracking — `ACTIVE`, `INACTIVE`, `OUT_OF_STOCK`
- Auto-managed `createdAt` and `updatedAt` timestamps

### Search and Filter
- Search products by name (case-insensitive, partial match)
- Filter products by category (exact match)
- Filter products by status (exact match)

### Validation and Error Handling
- Required field validation — name, price, quantity, status
- Price must be a positive number
- Quantity cannot be negative
- Returns `400 Bad Request` with field-level error messages on invalid input
- Returns `404 Not Found` with a clear message when a product does not exist
- Global exception handler catches all errors in one place

---

## 03. Technologies Used

| Technology | Purpose |
|-----------|---------|
| Java 17 | Core programming language |
| Spring Boot 3.5.13 | Framework for building and running the application |
| Spring Web | Building REST API endpoints using `@RestController` |
| Spring Data JPA | Database access without writing SQL manually |
| Hibernate | ORM that maps Java classes to database tables |
| H2 Database | In-memory database for development and testing |
| MySQL | Relational database for production use |
| Maven | Build tool and dependency management |
| Lombok | Reduces boilerplate — auto-generates getters, setters, constructors |
| Spring Boot Validation | Input validation using `@NotBlank`, `@Positive`, `@PositiveOrZero` |
| Spring Boot DevTools | Auto-restarts the app on code changes during development |
| Postman | Manual API testing tool |

---

## 04. Project Structure

```
InventoryHub-API/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/inventoryhub/inventoryhubapi/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── ProductController.java          # Handles all HTTP requests
│   │   │       ├── service/
│   │   │       │   ├── ProductService.java             # Service interface
│   │   │       │   └── ProductServiceImpl.java         # Business logic implementation
│   │   │       ├── repository/
│   │   │       │   └── ProductRepository.java          # Database access layer
│   │   │       ├── entity/
│   │   │       │   └── Product.java                    # JPA entity mapped to products table
│   │   │       ├── dto/
│   │   │       │   ├── ProductRequestDTO.java          # Input data from client
│   │   │       │   └── ProductResponseDTO.java         # Output data sent to client
│   │   │       ├── exception/
│   │   │       │   ├── ProductNotFoundException.java   # Custom 404 exception
│   │   │       │   └── GlobalExceptionHandler.java     # Handles all exceptions globally
│   │   │       │
│   │   │       └── InventoryhubapiApplication.java     # Application entry point
│   │   │
│   │   └── resources/
│   │       └── application.properties                  # App and database configuration
│   │
│   └── test/
│       └── java/
│           └── com/inventoryhub/inventoryhubapi/
│               └── InventoryhubapiApplicationTests.java    # Integration tests
│
├── .gitattributes                                          # Git attributes
├── .gitignore                                              # Git ignore rules
├── mvnw                                                    # Maven wrapper (Unix)
├── mvnw.cmd                                                # Maven wrapper (Windows)
├── pom.xml                                                 # Maven dependencies and build config
└── README.md                                               # Readme file
```

### Layer Responsibilities

| Layer | Class | Responsibility |
|-------|-------|---------------|
| Controller | `ProductController` | Receives HTTP requests, calls service, returns responses |
| Service | `ProductServiceImpl` | Contains all business logic, maps DTOs to entities |
| Repository | `ProductRepository` | Talks to the database using JPA |
| Entity | `Product` | Represents the `products` table in the database |
| DTO | `ProductRequestDTO` / `ProductResponseDTO` | Controls what data comes in and goes out |
| Exception | `GlobalExceptionHandler` | Catches errors and returns clean JSON error responses |

---

## 05. API Endpoints

**Base URL:** `http://localhost:8080/api/products`

### Endpoints Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/products` | Create a new product |
| `GET` | `/api/products` | Get all products |
| `GET` | `/api/products/{id}` | Get a single product by ID |
| `PUT` | `/api/products/{id}` | Update a product by ID |
| `DELETE` | `/api/products/{id}` | Delete a product by ID |
| `GET` | `/api/products/search?name={keyword}` | Search products by name |
| `GET` | `/api/products/category/{category}` | Filter products by category |
| `GET` | `/api/products/status/{status}` | Filter products by status |

---

### POST `/api/products` — Create a Product

**Request Body:**

```json
{
    "name": "Wireless Mouse",
    "description": "Ergonomic wireless mouse with USB receiver",
    "price": 29.99,
    "quantity": 100,
    "category": "Electronics",
    "supplierName": "TechSupplies Co.",
    "status": "ACTIVE"
}
```

**Field Details:**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `name` | String | Yes | Product name |
| `description` | String | No | Short product description |
| `price` | Decimal | Yes | Must be a positive number |
| `quantity` | Integer | Yes | Must be zero or greater |
| `category` | String | No | Product category |
| `supplierName` | String | No | Name of the supplier |
| `status` | String | Yes | `ACTIVE`, `INACTIVE`, or `OUT_OF_STOCK` |

---

### GET `/api/products` — Get All Products

No request body required.

---

### GET `/api/products/{id}` — Get Product by ID

```
GET http://localhost:8080/api/products/1
```

---

### PUT `/api/products/{id}` — Update a Product

Same request body structure as POST. All fields must be provided.

```
PUT http://localhost:8080/api/products/1
```

---

### DELETE `/api/products/{id}` — Delete a Product

```
DELETE http://localhost:8080/api/products/1
```

Returns a plain text confirmation message.

---

### GET `/api/products/search?name={keyword}` — Search by Name

```
GET http://localhost:8080/api/products/search?name=mouse
```

- Case-insensitive
- Partial match — `mouse` matches `Wireless Mouse`, `Gaming Mouse`, etc.

---

### GET `/api/products/category/{category}` — Filter by Category

```
GET http://localhost:8080/api/products/category/Electronics
```

- Exact match, case-sensitive

---

### GET `/api/products/status/{status}` — Filter by Status

```
GET http://localhost:8080/api/products/status/ACTIVE
```

- Accepted values: `ACTIVE`, `INACTIVE`, `OUT_OF_STOCK`
- Exact match, case-sensitive

---

## 06. Sample API Responses

### Success — Create Product (`201 Created`)

```json
{
    "id": 1,
    "name": "Wireless Mouse",
    "description": "Ergonomic wireless mouse with USB receiver",
    "price": 29.99,
    "quantity": 100,
    "category": "Electronics",
    "supplierName": "TechSupplies Co.",
    "status": "ACTIVE",
    "createdAt": "2025-07-15T10:30:00",
    "updatedAt": "2025-07-15T10:30:00"
}
```

### Success — Delete Product (`200 OK`)

```
Product with ID 1 deleted successfully
```

### Error — Product Not Found (`404 Not Found`)

```json
{
    "status": 404,
    "error": "Not Found",
    "message": "Product with ID 9999 not found",
    "timestamp": "2025-07-15T10:35:00"
}
```

### Error — Validation Failed (`400 Bad Request`)

```json
{
    "status": 400,
    "error": "Bad Request",
    "message": "Validation failed",
    "errors": {
        "name": "Product name must not be blank",
        "price": "Price must be a positive number",
        "quantity": "Quantity cannot be negative"
    },
    "timestamp": "2025-07-15T10:35:00"
}
```

---

## 07. Database Schema

The application uses a single table called `products`.

### products Table

| Column | Data Type | Constraints | Description |
|--------|-----------|-------------|-------------|
| `id` | `BIGINT` | PRIMARY KEY, AUTO_INCREMENT | Unique product identifier |
| `name` | `VARCHAR(255)` | NOT NULL | Product name |
| `description` | `TEXT` | NULLABLE | Product description |
| `price` | `DECIMAL(10,2)` | NOT NULL | Product price |
| `quantity` | `INT` | NOT NULL | Units in stock |
| `category` | `VARCHAR(255)` | NULLABLE | Product category |
| `supplier_name` | `VARCHAR(255)` | NULLABLE | Supplier name |
| `status` | `VARCHAR(255)` | NULLABLE | Product status |
| `created_at` | `TIMESTAMP` | NOT UPDATABLE | Auto-set on creation |
| `updated_at` | `TIMESTAMP` | — | Auto-updated on every save |

### Status Values

| Value | Meaning |
|-------|---------|
| `ACTIVE` | Product is available in inventory |
| `INACTIVE` | Product is discontinued or unavailable |
| `OUT_OF_STOCK` | Product exists but has zero stock |

### SQL Table Reference

```sql
CREATE TABLE products (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(255) NOT NULL,
    description    TEXT,
    price          DECIMAL(10, 2) NOT NULL,
    quantity       INT NOT NULL,
    category       VARCHAR(255),
    supplier_name  VARCHAR(255),
    status         VARCHAR(255),
    created_at     TIMESTAMP,
    updated_at     TIMESTAMP
);
```

> The table is created automatically by Hibernate on application startup. You do not need to run this SQL manually.

---

## 08. How to Run the Project

### Prerequisites

Make sure you have the following installed:

| Tool | Version | Purpose |
|------|---------|---------|
| Java JDK | 17 or higher | Run the application |
| Maven | 3.6+ | Build and manage dependencies |
| IntelliJ IDEA / VS Code | Any recent version | IDE for running the project |
| Postman | Any version | Testing the API endpoints |
| MySQL | 8.0+ | Only needed if switching from H2 to MySQL |

---

### Step 1 — Clone the Repository

```bash
git clone https://github.com/Himanshu76-Coder/InventoryHub-API.git
cd InventoryHub-API
```

---

### Step 2 — Open the Project in Your IDE

Open the project folder in IntelliJ IDEA or VS Code. Wait for Maven to download all dependencies automatically.

---

### Step 3 — Configure the Database

The project is pre-configured to use **H2 in-memory database** by default. No setup is needed to run it immediately.

Open `src/main/resources/application.properties` and confirm the H2 section is active:

```properties
spring.datasource.url=jdbc:h2:mem:inventory_db
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=root
spring.datasource.password=
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update
```

#### Switching to MySQL (Optional)

1. Comment out the entire H2 block in `application.properties`
2. Uncomment the MySQL block
3. Fill in your MySQL username and password
4. Create the database manually in MySQL:

```sql
CREATE DATABASE inventory_db;
```

5. Change `ddl-auto` from `update` to `update` — Hibernate will create the table automatically

---

### Step 4 — Run the Application

**From IntelliJ IDEA:**
- Open `InventoryhubapiApplication.java`
- Click the green Run button next to the `main` method

**From the terminal:**

```bash
mvn spring-boot:run
```

You should see this in the console:

```
Started InventoryhubapiApplication in X.XXX seconds
```

---

### Step 5 — Verify the Application is Running

Open your browser and go to:

```
http://localhost:8080/api/products
```

You should get a `200 OK` response with an empty array `[]` — this confirms the app is running and the database is connected.

**H2 Console (development only):**

```
http://localhost:8080/h2-console
```

Login with:
- JDBC URL: `jdbc:h2:mem:inventory_db`
- Username: `root`
- Password: *(leave empty)*

---

## 09. Testing the Project

**Base URL:** `http://localhost:8080/api/products`

**Testing Tool:** Postman

For POST and PUT requests — set Body → `raw` → `JSON` in Postman.

### Recommended Testing Flow

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | `POST /api/products` with valid data | `201 Created` + product with generated `id` |
| 2 | `GET /api/products` | `200 OK` + array with the created product |
| 3 | `GET /api/products/1` | `200 OK` + single product matching ID 1 |
| 4 | `PUT /api/products/1` with updated data | `200 OK` + product with updated fields |
| 5 | `GET /api/products/search?name=mouse` | `200 OK` + matching products |
| 6 | `GET /api/products/category/Electronics` | `200 OK` + products in that category |
| 7 | `GET /api/products/status/ACTIVE` | `200 OK` + all active products |
| 8 | `DELETE /api/products/1` | `200 OK` + success message |
| 9 | `GET /api/products/1` after delete | `404 Not Found` |

### Error Scenario Tests

| Test | What to Send | Expected Response |
|------|-------------|-------------------|
| Non-existing ID | `GET /api/products/9999` | `404 Not Found` |
| Empty name | `POST` with `"name": ""` | `400 Bad Request` |
| Negative price | `POST` with `"price": -10` | `400 Bad Request` |
| Negative quantity | `POST` with `"quantity": -5` | `400 Bad Request` |
| Missing required fields | `POST` with only `"description"` | `400 Bad Request` with all missing field errors |
| Update non-existing product | `PUT /api/products/9999` | `404 Not Found` |
| Delete non-existing product | `DELETE /api/products/9999` | `404 Not Found` |

---

## 10. Learning Objectives

| Skill | How It Is Demonstrated |
|-------|----------------------|
| REST API design | 8 endpoints covering full CRUD, search, and filter |
| Layered architecture | Separate Controller, Service, Repository, Entity, DTO, Exception packages |
| Spring Boot basics | Auto-configuration, component scanning, application startup |
| Spring Data JPA | `JpaRepository` with custom query methods for search and filter |
| Hibernate ORM | Entity mapping, auto table creation, `@CreationTimestamp`, `@UpdateTimestamp` |
| DTO pattern | `ProductRequestDTO` for input, `ProductResponseDTO` for output — entity never exposed directly |
| Input validation | `@NotBlank`, `@NotNull`, `@Positive`, `@PositiveOrZero` on DTO fields |
| Exception handling | `ProductNotFoundException` + `GlobalExceptionHandler` with `@RestControllerAdvice` |
| Constructor injection | Dependencies injected via constructor, not `@Autowired` |
| H2 and MySQL | In-memory database for development, MySQL config ready for production |
| Manual DTO mapping | `mapToEntity()` and `mapToResponseDTO()` methods — no MapStruct, easy to read |
| HTTP status codes | Correct use of `201 Created`, `200 OK`, `400 Bad Request`, `404 Not Found` |
| API testing | Full manual testing workflow using Postman |

---

## 11. Author

**Himanshu Kumavat**
- This is a beginner-level project built to practice Java backend development with Spring Boot
- GitHub: https://github.com/Himanshu76-Coder
