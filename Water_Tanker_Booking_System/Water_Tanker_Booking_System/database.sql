-- WATER TANKER BOOKING SYSTEM
-- MySQL Database Script

CREATE DATABASE IF NOT EXISTS water_tanker_db;
USE water_tanker_db;

CREATE TABLE IF NOT EXISTS Customer (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    mobile VARCHAR(10) NOT NULL,
    address VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS Admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS Tanker (
    tanker_id INT PRIMARY KEY AUTO_INCREMENT,
    tanker_number VARCHAR(50) NOT NULL UNIQUE,
    capacity DOUBLE NOT NULL,
    tanker_type VARCHAR(50) NOT NULL,
    price DOUBLE NOT NULL,
    status VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS Booking (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    tanker_id INT NOT NULL,
    booking_date DATE NOT NULL,
    delivery_address VARCHAR(255) NOT NULL,
    amount DOUBLE NOT NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES Customer(customer_id),
    FOREIGN KEY (tanker_id) REFERENCES Tanker(tanker_id)
);

CREATE TABLE IF NOT EXISTS Delivery (
    delivery_id INT PRIMARY KEY AUTO_INCREMENT,
    booking_id INT NOT NULL UNIQUE,
    driver_name VARCHAR(100) NOT NULL,
    driver_mobile VARCHAR(10) NOT NULL,
    delivery_status VARCHAR(50) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES Booking(booking_id)
);

CREATE TABLE IF NOT EXISTS Payment (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    booking_id INT NOT NULL,
    amount DOUBLE NOT NULL,
    payment_date DATE NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES Booking(booking_id)
);

CREATE TABLE IF NOT EXISTS Cancellation_Refund (
    cancellation_id INT PRIMARY KEY AUTO_INCREMENT,
    booking_id INT NOT NULL,
    reason VARCHAR(255) NOT NULL,
    cancellation_date DATE NOT NULL,
    refund_amount DOUBLE NOT NULL,
    refund_status VARCHAR(30) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES Booking(booking_id)
);

-- Sample admin
INSERT INTO Admin(name, email, password)
VALUES ('System Admin', 'admin@gmail.com', 'admin123');

-- Sample customers
INSERT INTO Customer(name, email, password, mobile, address)
VALUES
('Rahul Sharma', 'rahul@gmail.com', '1234', '9876543210', 'Harda, Madhya Pradesh'),
('Amit Verma', 'amit@gmail.com', '1234', '9123456780', 'Indore, Madhya Pradesh');

-- Sample tankers
INSERT INTO Tanker(tanker_number, capacity, tanker_type, price, status)
VALUES
('WT-101', 5000, 'Water Tanker', 1500, 'Available'),
('WT-102', 8000, 'Water Tanker', 2200, 'Available'),
('WT-103', 10000, 'Large Tanker', 2800, 'Available'),
('WT-104', 5000, 'Water Tanker', 1600, 'Maintenance');
