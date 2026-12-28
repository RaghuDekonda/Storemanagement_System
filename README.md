# Storemanagement_System

A role-based store management application for managing employees, products, inventory, and sales. It combines a Spring Boot REST API with a lightweight HTML/CSS/JavaScript dashboard.

## Features

- Role-based authentication and authorization
- Employee creation, update, deletion, and search
- Product and inventory management
- Product search by ID or name
- Sales desk operations that reduce stock quantity
- Browser dashboard that presents actions based on the selected role

## Tech Stack

- Java 25
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Security with HTTP Basic authentication
- Spring Data JPA
- Hibernate
- MySQL
- Maven Wrapper
- HTML, CSS, and JavaScript
- JUnit 5

## Project Structure

```text
src/main/java/com/raghuraj/storemanagement/
  StoremanagementApplication.java
  controller/       REST controllers
  entity/           JPA entities
  model/            API request/response models
  repository/       Spring Data repositories
  service/          Service interfaces
  serviceimplementation/
  secutiry/         Security configuration

src/main/resources/
  application.properties
  static/
    index.html
    dashboard.html
    style.css
    login.js
    dashboard.js
    actions.js
    api.js
```

## Prerequisites

- Java 25 or a compatible JDK
- MySQL 8 or a compatible MySQL server
- Maven is not required separately; use the included Maven Wrapper

Verify Java:

```powershell
java -version
```

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE raghuraj;
```

Configure the database connection in `src/main/resources/application.properties`:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/raghuraj}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Copy `.env.example` to `.env` and replace the database values for local VS Code launches:

```text
DB_URL=jdbc:mysql://localhost:3306/raghuraj
DB_USERNAME=YOUR_MYSQL_USERNAME
DB_PASSWORD=YOUR_MYSQL_PASSWORD
```

The application uses Hibernate to create or update its tables automatically.

## Run the Application

From the project directory on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Then open:

```text
http://localhost:8080/
```

To build a runnable JAR:

```powershell
.\mvnw.cmd clean package
java -jar target/storemanagement-0.0.1-SNAPSHOT.jar
```

## Demo Accounts

The current security setup uses in-memory accounts. These credentials are intended only for local development and demonstrations.

| Role | Username | Password |
|---|---|---|
| Manager | `StoreManager` | `Manager@123` |
| Product Manager | `ProductManager` | `PManager@123` |
| Cashier | `Cashier` | `RaghurajStore` |

For deployment, replace the in-memory users with a persistent user store, external identity provider, or environment-based configuration. Do not commit real passwords or production credentials.

## Role Permissions

| Role | Permissions |
|---|---|
| Manager | Manage employees and products; view employee records; perform sales-desk operations |
| Product Manager | Manage products and view employee records; perform sales-desk operations |
| Cashier | View products and sell products |

All API authorization is enforced by Spring Security. The role selected in the login page only controls which dashboard actions are displayed.

## REST API

### Employees

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/employees/add` | Manager | Add an employee |
| `POST` | `/employees/update/{employeeID}` | Manager | Update an employee |
| `POST` | `/employees/delete/{employeeID}` | Manager | Delete an employee |
| `GET` | `/employees/read/readAll` | Manager, Product Manager | List all employees |
| `GET` | `/employees/read/byRole/{role}` | Manager, Product Manager | Find employees by role |
| `GET` | `/employees/read/byName/{name}` | Manager, Product Manager | Find employees by name |

Example employee request body:

```json
{
  "employeeId": "E101",
  "employeeName": "Jane Doe",
  "employeeEmail": "jane@example.com",
  "employeePhone": "9876543210",
  "employeeRole": "CASHIER"
}
```

### Products

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/product/add` | Manager, Product Manager | Add a product |
| `POST` | `/product/update/{productId}` | Manager, Product Manager | Update a product |
| `POST` | `/product/delete/{productId}` | Manager, Product Manager | Delete a product |
| `POST` | `/product/desk/sell` | Manager, Product Manager, Cashier | Sell a product and reduce stock |
| `GET` | `/product/desk/all` | Manager, Product Manager, Cashier | List products |
| `GET` | `/product/desk/id/{productId}` | Manager, Product Manager, Cashier | Find a product by ID |
| `GET` | `/product/desk/name/{productName}` | Manager, Product Manager, Cashier | Find a product by name |

Example product request body:

```json
{
  "productName": "Notebook",
  "productPrice": "25",
  "productQuantity": "50",
  "productAddedBy": "ProductManager"
}
```

Example sell request body:

```json
{
  "productName": "Notebook",
  "productQuantity": "2"
}
```

## Authentication

Protected endpoints use HTTP Basic authentication:

```text
Authorization: Basic <base64(username:password)>
```

Example request:

```powershell
curl.exe -u StoreManager:Manager@123 http://localhost:8080/employees/read/readAll
```

You can also sign in through the web dashboard; it stores the session credentials in browser session storage and sends them with each API request.

## Testing

Run the test suite:

```powershell
.\mvnw.cmd test
```

## Screenshots

The repository includes overview images:

- [Store Management Project Overview](<StoreManagement%20Project%20Overview.png>)
- [Store Management Retail Overview](<StoreManagement%20Retail%20Overview.png>)

## Known Project Notes

- Database credentials and demo users are currently configured as local defaults. Move production values to environment variables or a secret manager before deployment.
- CSRF is disabled because the API is primarily designed for HTTP Basic authentication and same-origin dashboard use.
- HTTP Basic authentication sends credentials on every request and should be used with HTTPS in a non-local environment.
