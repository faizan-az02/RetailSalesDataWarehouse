# Retail Sales Data Warehouse with Mesh Join Algorithm

A data warehouse implementation that processes retail transaction data using the **Mesh Join algorithm** for efficient in-memory joins, transforming raw CSV data into a star-schema dimensional model for business intelligence and analytics.

---

## Overview

This project implements an end-to-end ETL pipeline that:  

- Processes transaction data using the **Mesh Join algorithm**  
- Enriches transactions with customer and product dimensions  
- Loads data into a **star-schema data warehouse**  
- Provides advanced SQL analytics for business insights  

The workflow focuses on a **mesh join** approach to generate master datasets for the warehouse, followed by automated population of dimension and fact tables.  

---

## Technologies

- **Java** – Mesh Join implementation with JDBC connectivity  
- **MySQL** – Relational database for dimensions and data warehouse  
- **Python** – Data preprocessing and ETL scripts  
- **SQL** – Analytical queries with CTEs, window functions, and views  

---

## Prerequisites

- Java Development Kit (JDK)  
- MySQL Server  
- Python 3.x with `pandas` and `mysql-connector-python`  
- MySQL JDBC Driver (`mysql-connector-j-9.1.0.jar`)  

---

## Project Structure

### Core Java Files
- `MeshJoin.java` – Main application implementing the Mesh Join algorithm  
- `Combined_Transaction.java` – Transaction data model with enriched attributes  
- `Customer.java` – Customer dimension model  
- `Product.java` – Product dimension model  

### Database Scripts
- `MeshJoin_DW.sql` – Creates dimension tables for Mesh Join processing  
- `Create_DW.sql` – Creates star-schema data warehouse structure  
- `Queries.sql` – Analytical SQL queries for business intelligence  

### Data Processing Scripts
- `date_converter.py` – Date format normalization  
- `date_time_extractor.py` – Date/time field extraction  
- `products_fixer.py` – Product data cleaning  
- `sales_insert.py` – Fact table population  

### Data Files
- `transactions_data.csv` – Raw transaction stream  
- `customers_data.csv` – Customer dimension data  
- `products_data.csv` – Product dimension data  
- `Derived Datasets/` – Processed and transformed datasets  

---

## Step-by-Step Workflow

### Step 1: Database Schema Setup
- Open `MeshJoin_DW.sql` to create the database schema.  
- This automatically creates the **database, dimension tables, relations, and fact table**.  

### Step 2: Prepare Master Data for Mesh Join
- Place **products** and **customers** data into the `meshjoin` database.  
- Files labeled `"meshjoin"` are dedicated for this purpose.  

### Step 3: Run Mesh Join
- Open `MeshJoin.java` along with `Customer.java`, `Product.java`, `Combined_Transaction.java`.  
- Ensure the MySQL JDBC connector is in the project folder.  
- Compile and run:  
```bash
javac -cp mysql-connector-j-9.1.0.jar *.java
java -cp .:mysql-connector-j-9.1.0.jar MeshJoin
```  
- Generates `meshjoin_output.csv` with **combined enriched transaction data**.  

### Step 4: Prepare Dimension Tables
- Use the `.csv` output to create datasets for each **dimension table**.  
- Import these datasets into MySQL using the **Import Wizard**.  
- Optional: Use provided Python scripts to transform data into the required format.  

### Step 5: Populate Fact Table
- Run `sales_insert.py` to populate the **fact table**.  
- Automatically calculates sales metrics and inserts data.  

### Step 6: Analytics and Insights
- Execute queries from `Queries.sql` against the warehouse database to derive insights:  
  - Top-performing products  
  - Store and regional performance  
  - Seasonal trends and growth analysis  
  - Revenue outlier detection  

---

## Key Features

- **Mesh Join Algorithm** – Efficient in-memory join with partitioned dimension tables  
- **Data Deduplication** – Automatic detection and removal of duplicates  
- **Star Schema Design** – Optimized for analytical queries  
- **Automated ETL Pipeline** – Transforms raw CSV data into dimension and fact tables  
- **Advanced Analytics** – Revenue, growth, seasonal trends, and outlier detection  

---

## Output

The Mesh Join process generates `meshjoin_output.csv` containing:  

- Customer information  
- Product details  
- Calculated sales metrics  
- Timestamp and transaction metadata  

---

## Analytics Capabilities

The data warehouse supports queries for:  

- Top products by revenue and time period  
- Store performance and quarterly growth  
- Seasonal sales patterns  
- Revenue volatility and trend analysis  
- Multi-dimensional rollup aggregations  

