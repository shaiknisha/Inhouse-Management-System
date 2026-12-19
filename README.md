# Inhouse Management System

## Project Overview

The Inhouse Management System is a Java-based desktop application designed to simplify inventory management, product administration and billing operations. The application provides a graphical user interface for administrators to manage product records, monitor stock quantities and calculate transaction costs.

The system integrates Java Swing with a MySQL database using JDBC to perform database operations.

## Key Features

- Administrator login and authentication.
- Add new products to the inventory.
- View product information, pricing and available quantities.
- Update existing product prices and stock quantities.
- Delete product records.
- Add products to a shopping cart.
- Calculate transaction totals automatically.
- Calculate the final billing amount, including 15% VAT.
- Display product and transaction information through a graphical user interface.
- Use parameterized SQL queries through PreparedStatement.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical user interface |
| Java AWT | Layout and event handling |
| MySQL | Database management |
| JDBC | Database connectivity |
| SQL | Database queries and CRUD operations |
| Object-Oriented Programming | Modular application development |

## Project Structure

| File | Description |
|---|---|
| DBConnection.java | Database connectivity and administrator authentication |
| login.java | Administrator login interface |
| Home.java | Main application dashboard |
| Insert.java | Add new products |
| Update.java | Update product information |
| DeleteProduct.java | Delete product records |
| ProductInfo.java | Display inventory information |
| Transaction.java | Shopping cart and billing module |
| Transaction6.java | Transaction and checkout interface |
| Insertion.java | Database sample data insertion |
| FontListExample.java | Available system font utility |

## Database Structure

The application uses a MySQL database named Inhouse.

The source code references the following tables:

- ADMIN – Administrator authentication details.
- products – Product ID, name, price and quantity.
- customers – Customer records.
- orders – Order information.

## Installation and Setup

1. Install the Java Development Kit (JDK).
2. Install MySQL Server.
3. Download or clone this repository.
4. Open the project in Eclipse, IntelliJ IDEA or another Java IDE.
5. Add the MySQL Connector/J library to the project.
6. Create the Inhouse database and the required tables.
7. Configure local database credentials in the connection code.
8. Resolve any package imports and database schema inconsistencies.
9. Run the MyGui class inside login.java to launch the login interface.

## Application Workflow

Administrator Login → Home Dashboard → Product Management → Shopping Cart → Billing and Checkout

## Learning Outcomes

- Java desktop application development.
- Object-oriented programming concepts.
- Relational database integration.
- CRUD operations using SQL.
- GUI development using Java Swing.
- Event-driven programming.
- Database authentication.
- Inventory and billing logic.

## Future Enhancements

- Password hashing and improved authentication.
- Automatic inventory updates after checkout.
- Transaction history and sales reporting.
- Invoice generation.
- Enhanced input validation and exception handling.
- Environment-based database configuration.
- Improved user interface.

## Project Type

Collaborative academic project developed to demonstrate Java programming, database management and desktop application development concepts.

## Contributor

S Nisha Thabassum

Developed as part of a collaborative academic team project.
