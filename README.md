# AI Inventory Management System

A web-based Inventory Management System developed as part of a Hackathon Project using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript.

The application is designed to simplify inventory operations by managing products, suppliers, purchase orders, stock transactions, and users through a centralized system.

## Project Overview

The AI Inventory Management System provides a structured approach to inventory management with a layered backend architecture and a web-based frontend.

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs

### Frontend
- HTML
- CSS
- JavaScript

### Database
- MySQL

### Development Tools
- Visual Studio Code
- MySQL Workbench
- Postman
- Git and GitHub

## Project Structure

```text
inventory-management/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/inventory/inventory_management/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── entity/
│       │       ├── repository/
│       │       ├── security/
│       │       └── service/
│       │
│       └── resources/
│           └── application.properties
│
├── frontend/
│
├── pom.xml
└── README.md
```

*Note: Update the structure above if your actual frontend and resource folders use different locations.*

## Key Modules

- **Product Management:** Manage product information.
- **Supplier Management:** Maintain supplier details.
- **Purchase Order Management:** Manage purchase orders.
- **Stock Transaction Management:** Handle inventory stock transactions.
- **Dashboard:** Provide an overview of inventory operations.
- **User Management:** Manage application users.

## Architecture

The backend follows a layered architecture:

1. **Controller Layer:** Handles incoming HTTP requests.
2. **Service Layer:** Contains business logic.
3. **Repository Layer:** Handles database operations.
4. **Entity Layer:** Defines database entities.
5. **DTO Layer:** Transfers data between application layers.

## Database

MySQL is used as the relational database to store and manage inventory-related information.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/suroju-sanjay/ai-inventory-management-system.git
```

2. Open the project in Visual Studio Code.

3. Configure your MySQL database in `application.properties`.

4. Update database credentials.

5. Run the Spring Boot application.

6. Start the frontend using your configured frontend setup.

## Future Enhancements

- AI-based demand forecasting.
- Automated low-stock alerts.
- Intelligent inventory recommendations.
- Stock prediction and analytics.

## Developer

**Sanjay Suroju**

- GitHub: https://github.com/suroju-sanjay

## Project Type

Hackathon Project

---

**Note:** AI-based features are planned future enhancements; the current implementation focuses on inventory management functionality.
