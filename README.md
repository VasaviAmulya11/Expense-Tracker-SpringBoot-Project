# Expense Tracker REST API

## Project Overview

The Expense Tracker REST API is a backend application developed using Java and Spring Boot. It helps users manage their daily expenses by creating, viewing, updating, and deleting expense records.

The application provides RESTful endpoints to perform CRUD operations and uses MySQL as the database to store expense information.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman
- Eclipse IDE

## Features

- Create a new expense.
- Retrieve all expenses.
- Retrieve an expense using its ID.
- Retrieve expenses based on category.
- Update existing expense details.
- Delete an expense using its ID.
- Store expense records in a MySQL database.

## Project Structure

```text
expensetracker
│
├── src/main/java
│   └── com.vcube.expensetracker
│       ├── controller
│       │   └── ExpenseController.java
│       │
│       ├── service
│       │   └── ExpenseTrackerService.java
│       │
│       ├── repository
│       │   └── ExpenseTrackerRepo.java
│       │
│       ├── model
│       │   └── ExpenseTracker.java
│       │
│       └── ExpensetrackerApplication.java
│
├── src/main/resources
│   └── application.properties
│
└── pom.xml
```

## Expense Details

Each expense record contains the following fields:

| Field | Description |
|---|---|
| title | Expense title |
| description | Expense description |
| amount | Expense amount |
| category | Expense category |
| paymentmode | Payment method |
| expenseDate | Date of expense |
| merchantName | Shop or merchant name |
| location | Expense location, if included in the model |

## REST API Endpoints

**Base URL:**

`http://localhost:9999/expense`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new expense |
| GET | `/getExpenses` | Retrieve all expenses |
| GET | `/getExpense/{expenseId}` | Retrieve expense by ID |
| GET | `/getExpense/cat/{category}` | Retrieve expenses by category |
| PUT | `/update/{expenseId}` | Update expense details |
| DELETE | `/del/{expenseId}` | Delete an expense |
| GET | `/hello` | Test the application |

## Sample JSON Request

Use the following JSON data to create a new expense.

```json
{
  "title": "Grocery Shopping",
  "description": "Monthly grocery items",
  "amount": 2500.00,
  "category": "Food",
  "paymentmode": "UPI",
  "expenseDate": "2026-12-10",
  "merchantName": "Reliance Smart"
}
```

## Database Configuration

Configure your MySQL database in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expensetracker
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=9999
```

Update the database name, username, and password according to your local configuration.

## How to Run the Project

1. Clone or download the project.
2. Open the project in Eclipse IDE.
3. Configure MySQL database details in `application.properties`.
4. Make sure MySQL is running.
5. Run `ExpensetrackerApplication.java`.
6. The Spring Boot application starts on port `9999`.
7. Open Postman to test the REST API endpoints.

## API Testing

The application can be tested using Postman.

- POST – Create expense records.
- GET – Retrieve expense records.
- PUT – Update existing expense records.
- DELETE – Delete expense records.

## Future Enhancements

- React.js frontend integration.
- User registration and login.
- Monthly expense reports.
- Expense filtering by date.
- Expense summary and analytics.
- Graphical representation of expenses.

## Expected Outcome

The Expense Tracker REST API provides an easy way to manage daily expenses through RESTful services. It performs CRUD operations using Spring Boot, Spring Data JPA, and MySQL.

## Author

Developed as a Spring Boot learning project.
