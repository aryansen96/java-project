# Water Tanker Booking System

A beginner-friendly console-based college project using:

- Core Java
- OOP: classes, objects, encapsulation and simple inheritance-ready structure
- JDBC
- MySQL
- PreparedStatement
- ArrayList
- Basic try-catch exception handling
- Menu-driven console interface

No Spring Boot, Hibernate, Servlet, REST API, GUI, multithreading or advanced design patterns are used.

## 1. Project Features

### Main Menu
1. Admin Login
2. User Registration
3. User Login
4. Exit

### Admin
1. Customer Management
2. Tanker Management
3. Booking Management
4. Delivery Management
5. Payment Management
6. Cancellation and Refund Management
7. Reports and Search
8. Logout

### Customer
1. View available tankers
2. Book a tanker
3. View my bookings
4. Check delivery status
5. Make payment
6. View payment history
7. Cancel booking and check refund status
8. Update profile and address
9. Logout

## 2. Requirements

Install:

1. JDK 8 or newer
2. MySQL Server
3. Eclipse or IntelliJ IDEA
4. MySQL Connector/J JDBC driver

## 3. Database Setup

1. Open MySQL Workbench or MySQL Command Line.
2. Open `database.sql`.
3. Run the complete script.
4. It creates database `water_tanker_db` and all required tables.
5. It also inserts sample admin, customers and tankers.

### Default Admin

Email:
admin@gmail.com

Password:
admin123

### Sample Customer

Email:
rahul@gmail.com

Password:
1234

## 4. Important JDBC Configuration

Open:

`src/util/DBConnection.java`

The default settings are:

```java
private static final String URL = "jdbc:mysql://localhost:3306/water_tanker_db";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

Change `USER` and `PASSWORD` according to your MySQL installation.

For example, if your MySQL password is `mysql123`:

```java
private static final String PASSWORD = "mysql123";
```

## 5. Add MySQL Connector/J

Download the MySQL Connector/J `.jar` file.

### Eclipse

1. Create/open a Java project.
2. Copy the `src` folder into the project.
3. Right-click project.
4. Build Path -> Configure Build Path.
5. Libraries -> Classpath -> Add External JARs.
6. Select the MySQL Connector/J `.jar`.
7. Apply and Close.
8. Run `Main.java`.

### IntelliJ IDEA

1. Open the project folder.
2. Mark `src` as Sources Root if needed.
3. File -> Project Structure -> Libraries.
4. Add the MySQL Connector/J `.jar`.
5. Apply.
6. Run `Main.java`.

## 6. Project Structure

```text
Water_Tanker_Booking_System/
|
|-- src/
|   |-- Main.java
|   |
|   |-- model/
|   |   |-- Customer.java
|   |   |-- Admin.java
|   |   |-- Tanker.java
|   |   |-- Booking.java
|   |   |-- Delivery.java
|   |   |-- Payment.java
|   |   `-- CancellationRefund.java
|   |
|   |-- dao/
|   |   |-- CustomerDAO.java
|   |   |-- AdminDAO.java
|   |   |-- TankerDAO.java
|   |   |-- BookingDAO.java
|   |   |-- DeliveryDAO.java
|   |   |-- PaymentDAO.java
|   |   `-- CancellationDAO.java
|   |
|   `-- util/
|       |-- DBConnection.java
|       `-- Validation.java
|
|-- database.sql
`-- README.md
```

## 7. How the Project Works

### Registration

Customer enters:
- Name
- Email
- Password
- Mobile
- Address

Mobile validation is intentionally simple:

- Exactly 10 digits
- Numbers only

Email is checked before registration to prevent duplicate accounts.

### Booking

1. Customer views available tankers.
2. Customer selects tanker ID.
3. System checks that the tanker is available.
4. Booking is stored in MySQL.
5. Tanker status changes to `Booked`.

### Payment

The customer selects a booking and enters a payment method.

The project only records payment information. It does not connect to a real payment gateway.

Initial payment status is `Pending`. Admin can change it to `Paid`, `Failed` or `Refunded`.

### Delivery

Admin enters:
- Booking ID
- Driver name
- Driver mobile
- Delivery status

Customer can then check delivery information.

### Cancellation and Refund

Customer selects a booking and gives a cancellation reason.

The system:
- Creates a cancellation/refund request.
- Changes booking status to `Cancelled`.
- Makes the tanker `Available`.
- Sets refund status to `Pending`.

Admin can later update refund status.

## 8. OOP Concepts Used

### Class
Each entity has its own class, for example `Customer`, `Tanker` and `Booking`.

### Object
Objects are created from these classes:

```java
Customer c = new Customer(...);
Tanker t = new Tanker(...);
```

### Encapsulation
Model variables are private and accessed using getters and setters.

### Inheritance
A simple `Person` parent class is used. `Customer` and `Admin` extend `Person` and reuse the common `name` and `email` fields. This demonstrates basic inheritance without making the project complicated.

## 9. JDBC Concepts Used

The DAO classes use:

- Connection
- PreparedStatement
- ResultSet
- executeQuery()
- executeUpdate()
- try-catch

PreparedStatement is used for SQL values instead of directly joining user input into SQL strings.

## 10. Viva Explanation

A simple explanation:

"This is a console-based Water Tanker Booking System developed using Core Java and MySQL. Java is used for the application logic and MySQL stores customer, tanker, booking, delivery, payment and refund information. JDBC connects Java with MySQL. The project follows a simple model and DAO structure. Customers can register, log in, view tankers, book tankers, make payments and request cancellation. Admin can manage customers, tankers, bookings, deliveries, payments, refunds and reports."

## 11. Important Note

This is an academic project, not a production payment or security system.

Passwords are stored simply because the project is intended to demonstrate basic Java + JDBC + MySQL concepts. For a real application, password hashing, authentication controls and proper transaction handling should be added.

## 12. Common Errors

### "No suitable driver"

Make sure MySQL Connector/J is added to the project classpath.

### "Access denied for user root"

Check the username and password in `DBConnection.java`.

### "Unknown database"

Run `database.sql` first.

### "Communications link failure"

Make sure MySQL Server is running and the port is correct.

Default MySQL port used here:

`3306`
