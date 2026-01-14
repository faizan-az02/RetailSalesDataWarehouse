import pandas as pd

# Function to split 'Order Date' into 'Date' and 'Time'
def split_order_date(input_file, output_file):
    # Read the CSV file into a DataFrame
    df = pd.read_csv(input_file)
    
    # Ensure the 'Order Date' column exists
    if 'Order Date' in df.columns:
        # Convert 'Order Date' to datetime and split into 'Date' and 'Time'
        df['Date'] = pd.to_datetime(df['Order Date']).dt.date
        df['Time'] = pd.to_datetime(df['Order Date']).dt.time
        
        # Drop the original 'Order Date' column if not needed
        df = df.drop(columns=['Order Date'])
        
        # Save the updated DataFrame to a new CSV file
        df.to_csv(output_file, index=False)
        print(f"Updated CSV saved to {output_file}")
    else:
        print("'Order Date' column not found in the input file.")

# Example usage
input_csv = "transactions_data.csv"  # Replace with your input CSV file
output_csv = "output_orders.csv"  # Replace with your desired output CSV file
split_order_date(input_csv, output_csv)
