CREATE DATABASE IF NOT EXISTS DataWarehouse;

USE DataWarehouse;

DROP TABLE IF EXISTS SalesFact;
DROP TABLE IF EXISTS Transaction;
DROP TABLE IF EXISTS Product;
DROP TABLE IF EXISTS Customer;
DROP TABLE IF EXISTS Supplier;
DROP TABLE IF EXISTS Store;
DROP TABLE IF EXISTS Time;

CREATE TABLE Store (
    StoreID INT PRIMARY KEY,
    StoreName VARCHAR(255)
);

CREATE TABLE Product (
    ProductID INT PRIMARY KEY,
    ProductName VARCHAR(255),
    ProductPrice DECIMAL(10, 2)
);

CREATE TABLE Customer (
    CustomerID INT PRIMARY KEY,
    CustomerName VARCHAR(255),
    Gender VARCHAR(10)
);

CREATE TABLE Supplier (
    SupplierID INT PRIMARY KEY,
    SupplierName VARCHAR(255)
);

CREATE TABLE Transaction (
    OrderID INT PRIMARY KEY,
    Quantity INT
);

CREATE TABLE Time (
    OrderID INT PRIMARY KEY,
    TimeID INT,
    Time TIME,
    Date DATE
);

CREATE TABLE SalesFactTable (
    OrderID INT PRIMARY KEY,
    TimeID INT,
    ProductID INT,
    CustomerID INT,
    StoreID INT,
    SupplierID INT,
    Sales DECIMAL(10, 2),
    FOREIGN KEY (OrderID) REFERENCES Transaction(OrderID),
    FOREIGN KEY (OrderID) REFERENCES Time(OrderID),
    FOREIGN KEY (ProductID) REFERENCES Product(ProductID),
    FOREIGN KEY (CustomerID) REFERENCES Customer(CustomerID),
    FOREIGN KEY (StoreID) REFERENCES Store(StoreID),
    FOREIGN KEY (SupplierID) REFERENCES Supplier(SupplierID)
);
