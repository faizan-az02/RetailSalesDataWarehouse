import csv
from datetime import datetime

# Function to convert the date format
def convert_date_format(date_str):
    try:
        # Convert from DD/MM/YYYY HH:MM to YYYY-MM-DD HH:MM:SS
        date_obj = datetime.strptime(date_str, "%d/%m/%Y %H:%M")
        return date_obj.strftime("%Y-%m-%d %H:%M:%S")
    except ValueError as e:
        # Print out the problematic date string for debugging
        print(f"Error parsing date: {date_str} -> {e}")
        return None  # Return None or keep the original value

# Open the CSV file
with open('transactions_data.csv', mode='r') as infile, open('converted_file.csv', mode='w', newline='') as outfile:
    reader = csv.DictReader(infile)  # Read the input CSV file
    fieldnames = reader.fieldnames  # Get the fieldnames (column names)
    writer = csv.DictWriter(outfile, fieldnames=fieldnames)
    
    writer.writeheader()  # Write header to output file
    
    # Process each row
    for row in reader:
        # Assuming the column with the date is 'Order Date', modify as necessary
        row['Order Date'] = convert_date_format(row['Order Date'])
        writer.writerow(row)  # Write the modified row to the output file
