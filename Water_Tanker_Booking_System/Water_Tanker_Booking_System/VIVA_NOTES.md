# Viva Notes - Water Tanker Booking System

## Why Java?
Java is simple, object-oriented and suitable for console applications.

## Why MySQL?
MySQL stores the project data permanently.

## Why JDBC?
JDBC provides a connection between Java and MySQL.

## Why DAO?
DAO keeps database queries separate from menu/application code.

## Why PreparedStatement?
It makes SQL queries easier to handle and safer than directly joining input strings.

## Why ArrayList?
ArrayList stores multiple objects such as customers, tankers and bookings and is easy for beginners to understand.

## Main tables
Customer -> stores customer details.
Admin -> stores admin login.
Tanker -> stores tanker details.
Booking -> connects a customer with a tanker.
Delivery -> stores driver and delivery details.
Payment -> stores payment information.
Cancellation_Refund -> stores cancellation and refund requests.

## Primary Key
A primary key uniquely identifies a record.

## Foreign Key
A foreign key connects records between related tables.

## Encapsulation
Private fields + public getters/setters.

## Inheritance
`Customer` and `Admin` extend the simple `Person` class and reuse its common name and email fields.

## Exception Handling
try-catch is used around database operations and numeric input.

## Simple Project Flow

Main Menu
   |
   +-- Admin Login -> Admin Menu
   |
   +-- User Registration -> Customer table
   |
   +-- User Login -> Customer Menu
   |
   +-- Exit

Admin:
Customer -> Tanker -> Booking -> Delivery -> Payment -> Refund -> Reports

Customer:
View Tanker -> Book -> Payment -> Delivery -> Cancel/Refund

## Limitations
This is a college-level project. It does not implement real online payment, password hashing, email verification, SMS, GUI, REST APIs or advanced security.
