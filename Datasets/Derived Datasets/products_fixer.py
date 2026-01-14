import pandas as pd

# Read the CSV file into a pandas DataFrame
df = pd.read_csv('products_data.csv')

# Remove commas from the 'supplierName' column
df['supplierName'] = df['supplierName'].str.replace(',', '', regex=False)

# Get the unique supplier names and assign an index as the supplier ID
unique_suppliers = df['supplierName'].unique().tolist()

# Create a dictionary that maps supplier names to supplier IDs (based on their index)
supplier_id_map = {name: idx for idx, name in enumerate(unique_suppliers, start=1)}

# Assign a 'supplierID' to each row based on the 'supplierName'
df['supplierID'] = df['supplierName'].map(supplier_id_map)

# Print the modified DataFrame to check the result
print(df)

# Optionally, save the modified DataFrame back to a CSV
df.to_csv('modified_file.csv', index=False)
