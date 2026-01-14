import csv
import mysql.connector

# Connect to the database
db = mysql.connector.connect(
    host="localhost",
    user="root",
    password="1234",
    database="DataWarehouse"
)
cursor = db.cursor()

# Read the CSV file
try:
    with open("sales_fact.csv", mode="r") as file:
        reader = csv.DictReader(file, skipinitialspace=True)
        print("CSV Headers:", reader.fieldnames)  # Debugging: Print CSV headers

        for row in reader:
            try:
                # Read values from CSV
                order_id = int(row["Order ID"])
                customer_id = int(row["customer_id"])
                product_id = int(row["ProductID"])
                supplier_id = int(row["Supplier_ID"])
                store_id = int(row["Store ID"])
                time_id = int(row["Time ID"])

                # Fetch Product Price from the Product table
                cursor.execute("SELECT ProductPrice FROM Product WHERE ProductID = %s", (product_id,))
                product_price = cursor.fetchone()

                if product_price is None:
                    print(f"Error: ProductID {product_id} not found in Product table.")
                    continue

                product_price = product_price[0]

                # Fetch Quantity from Transaction table using Order_ID
                cursor.execute("SELECT Quantity FROM Transaction WHERE OrderID = %s", (order_id,))
                transaction_quantity = cursor.fetchone()

                if transaction_quantity is None:
                    print(f"Error: OrderID {order_id} not found in Transaction table.")
                    continue

                transaction_quantity = transaction_quantity[0]

                # Calculate Sales (ProductPrice * Quantity)
                sales = product_price * transaction_quantity

                # Insert the result into the SalesFactTable, including Time_ID
                cursor.execute("""
                    INSERT INTO SalesFactTable (OrderID, CustomerID, ProductID, StoreID, SupplierID, TimeID, Sales)
                    VALUES (%s, %s, %s, %s, %s, %s, %s)
                """, (order_id, customer_id, product_id, store_id, supplier_id, time_id, sales))
                db.commit()

            except ValueError as ve:
                print(f"Error parsing row {row}: {ve}")
            except mysql.connector.Error as err:
                print(f"Database error: {err}")
                db.rollback()

except FileNotFoundError:
    print("Error: The file 'sales_fact.csv' was not found.")
except Exception as e:
    print(f"An unexpected error occurred: {e}")
finally:
    # Close the connection
    cursor.close()
    db.close()
