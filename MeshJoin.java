import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.List;
import java.util.Queue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MeshJoin {

    public static void main(String[] args) throws IOException {
        int trans_count = 0;
        boolean toggle = false;
        int skipped_trans = 0;
        String output_file = "meshjoin_output.csv";
        String line = "";
        int output_lines = 0;
        boolean dup = false;
        Combined_Transaction current;
        Queue<Combined_Transaction> queue = new LinkedList<>();
        BufferedWriter writer = new BufferedWriter(new FileWriter(output_file, true));

        List<Customer> customers_partition_1 = new ArrayList<>();

        List<Customer> customers_partition_2 = new ArrayList<>();

        List<Customer> customers_partition_3 = new ArrayList<>();

        List<Customer> customers_partition_4 = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter database userame: ");
        String username = scanner.nextLine();

        String url = "jdbc:mysql://localhost:3306/meshjoin"; // Database

        System.out.print("Enter database Password: ");
        String password = scanner.nextLine();

        scanner.close();

        // Making Disk Buffer for Customers

        String query = "SELECT * FROM customer"; // Query for Customers Data from DB

        try{

        Connection connection = DriverManager.getConnection(url, username, password);

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(query);

        resultSet.next();

            while(customers_partition_1.size() < 25)
            {
                customers_partition_1.add(new Customer(resultSet.getString("Customer_Name"), resultSet.getInt("Customer_ID"), resultSet.getString("Gender")));

                resultSet.next();

            }

            while(customers_partition_2.size() < 25)
            {
                customers_partition_2.add(new Customer(resultSet.getString("Customer_Name"), resultSet.getInt("Customer_ID"), resultSet.getString("Gender")));

                resultSet.next();

            }

            while(customers_partition_3.size() < 25)
            {
                customers_partition_3.add(new Customer(resultSet.getString("Customer_Name"), resultSet.getInt("Customer_ID"), resultSet.getString("Gender")));

                resultSet.next();
            }

            while(customers_partition_4.size() < 25)
            {
                customers_partition_4.add(new Customer(resultSet.getString("Customer_Name"), resultSet.getInt("Customer_ID"), resultSet.getString("Gender")));

                resultSet.next();

            }
        }
        catch (SQLException e) {
            // Handle the exception (e.g., print the error message)
            e.printStackTrace();
        }

        System.out.println("Length of Customers Partition 1: " + customers_partition_1.size());
        System.out.println("Length of Customers Partition 2: " + customers_partition_2.size());
        System.out.println("Length of Customers Partition 3: " + customers_partition_3.size());
        System.out.println("Length of Customers Partition 4: " + customers_partition_4.size());

    // Making Disk Buffer for Products

        List<Product> products_partition_1 = new ArrayList<>();

        List<Product> products_partition_2 = new ArrayList<>();

        List<Product> products_partition_3 = new ArrayList<>();

        List<Product> products_partition_4 = new ArrayList<>();

        query = "SELECT * FROM product"; // Query for Customers Data from DB

        try{

        Connection connection = DriverManager.getConnection(url, username, password);

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(query);

        resultSet.next();

            while(products_partition_1.size() < 26)
            {
                products_partition_1.add(new Product(resultSet.getInt("Product_ID"), resultSet.getString("Product_Name"), resultSet.getFloat("Product_Price"), resultSet.getInt("Supplier_ID"), resultSet.getString("Supplier_Name"), resultSet.getInt("Store_ID"), resultSet.getString("Store_Name")));

                resultSet.next();

            }

            while(products_partition_2.size() < 25)
            {
                products_partition_2.add(new Product(resultSet.getInt("Product_ID"), resultSet.getString("Product_Name"), resultSet.getFloat("Product_Price"), resultSet.getInt("Supplier_ID"), resultSet.getString("Supplier_Name"), resultSet.getInt("Store_ID"), resultSet.getString("Store_Name")));

                resultSet.next();

            }

            while(products_partition_3.size() < 25)
            {
                products_partition_3.add(new Product(resultSet.getInt("Product_ID"), resultSet.getString("Product_Name"), resultSet.getFloat("Product_Price"), resultSet.getInt("Supplier_ID"), resultSet.getString("Supplier_Name"), resultSet.getInt("Store_ID"), resultSet.getString("Store_Name")));

                resultSet.next();
            }

            while(products_partition_4.size() < 25)
            {
                products_partition_4.add(new Product(resultSet.getInt("Product_ID"), resultSet.getString("Product_Name"), resultSet.getFloat("Product_Price"), resultSet.getInt("Supplier_ID"), resultSet.getString("Supplier_Name"), resultSet.getInt("Store_ID"), resultSet.getString("Store_Name")));

                resultSet.next();

            }
        }
        catch (SQLException e) {
            // Handle the exception (e.g., print the error message)
            e.printStackTrace();
        }

        System.out.println("Length of Products Partition 1: " + products_partition_1.size());
        System.out.println("Length of Products Partition 2: " + products_partition_2.size());
        System.out.println("Length of Products Partition 3: " + products_partition_3.size());
        System.out.println("Length of Products Partition 4: " + products_partition_4.size());

         //writing the headers in output file
        
         writer.write("Name, Customer ID, Gender, Order ID, Time ID, Order Date, Product ID, Quantity, Product Name, Product Price, Supplier ID, Supplier Name,Store ID, Store Name, Sales, Time Processed");

         writer.newLine();
 
         //Stream Buffer
 
         List<Integer> TransIDs = new ArrayList<>();

         String csvFile = "transactions_data.csv";
 
         BufferedReader br = new BufferedReader(new FileReader(csvFile));
 
         br.readLine();
 
         while ((line = br.readLine()) != null) {
 
             trans_count++;
 
             String[] columns = line.split(",");
 
             for (int i = 0; i < TransIDs.size(); i++)
             {
                 if (Integer.parseInt(columns[0]) == TransIDs.get(i))
                 {
                     dup = true;
                 }
 
             }
 
             if (dup == false)
             {
                 TransIDs.add(Integer.parseInt(columns[0]));
             }
             else
             {
                 skipped_trans++;
                 dup = false;
             }
         }
 
         br.close();
 
         System.out.println("Total Transactions " + trans_count);
 
         System.out.println("Duplicate Transactions Skipped: " + skipped_trans);
 
         br = new BufferedReader(new FileReader(csvFile));
 
         br.readLine();
 
         System.out.println("Applying Mesh Join and appending data to " + output_file);
 
         // queue size same as size of disk buffer
 
         for (int i = 0; i < 4; i++)
             {
                 line = br.readLine();
 
                 String[] columns = line.split(",");
 
                 queue.offer(new Combined_Transaction(Integer.parseInt(columns[0]), columns[1], Integer.parseInt(columns[2]), Integer.parseInt(columns[3]), Integer.parseInt(columns[4]), Integer.parseInt(columns[5])));
             }
 
         dup = true;
 
         while (queue.peek() != null) {
 
             current = queue.peek();
 
             while (dup == true)
             {
                 current = queue.peek();
 
                 for (int i = 0; i < TransIDs.size(); i++)
                 {
                     if (current.getOrder_id() == TransIDs.get(i))
                     {
                         dup = false;
                         TransIDs.remove(i);
                     }
                 }
 
                 if (dup == true)
                 {
                     queue.poll();
 
                     line = br.readLine();
 
                     if (line != null)
                     {
                         String[] columns = line.split(",");
                         queue.offer(new Combined_Transaction(Integer.parseInt(columns[0]), columns[1], Integer.parseInt(columns[2]), Integer.parseInt(columns[3]), Integer.parseInt(columns[4]), Integer.parseInt(columns[5])));
                     }
                 }
             }
 
             dup = true;
             // join with customers partitions
 
             toggle = false;
 
             while (toggle == false)
             {
                 for (int i = 0; i < customers_partition_1.size(); i++)
                 {
                     if (customers_partition_1.get(i).getID() == current.getCustomer__id())
                     {
                         toggle = true;
                         current.setName(customers_partition_1.get(i).getName());
                         current.setGender(customers_partition_1.get(i).getGender());
                     }
 
                     if (toggle == true)
                     {
                         break;
                     }
                 }
 
                 if (toggle == true)
                 {
                     break;
                 }
 
                 for (int i = 0; i < customers_partition_2.size(); i++)
                 {
                     if (customers_partition_2.get(i).getID() == current.getCustomer__id())
                     {
                         toggle = true;
                         current.setName(customers_partition_2.get(i).getName());
                         current.setGender(customers_partition_2.get(i).getGender());
                     }
 
                     if (toggle == true)
                     {
                         break;
                     }
                 }
 
                 if (toggle == true)
                 {
                     break;
                 }
 
                 for (int i = 0; i < customers_partition_3.size(); i++)
                 {
                     if (customers_partition_3.get(i).getID() == current.getCustomer__id())
                     {
                         toggle = true;
                         current.setName(customers_partition_3.get(i).getName());
                         current.setGender(customers_partition_3.get(i).getGender());
                     }
 
                     if (toggle == true)
                     {
                         break;
                     }
                 }
 
                 if (toggle == true)
                 {
                     break;
                 }
 
                 for (int i = 0; i < customers_partition_4.size(); i++)
                 {
                     if (customers_partition_4.get(i).getID() == current.getCustomer__id())
                     {
                         toggle = true;
                         current.setName(customers_partition_4.get(i).getName());
                         current.setGender(customers_partition_4.get(i).getGender());
                     }
 
                     if (toggle == true)
                     {
                         break;
                     }
                 }
 
                 if (toggle == true)
                 {
                     break;
                 }
 
                 toggle = true;
             }
 
             // join with products partitions
 
             toggle = false;
 
             while (toggle == false)
             {
                 for (int i = 0; i < products_partition_1.size(); i++)
                 {
                     if (products_partition_1.get(i).getProduct_id() == current.getProduct_id())
                     {
                         toggle = true;
                         current.setProductName(products_partition_1.get(i).getProductName());
                         current.setProductPrice(products_partition_1.get(i).getProductPrice());
                         current.setSupplierID(products_partition_1.get(i).getSupplierID());
                         current.setStoreName(products_partition_1.get(i).getStoreName());
                         current.setSupplierName(products_partition_1.get(i).getSupplierName());
                         current.setStoreID(products_partition_1.get(i).getStoreID());
                         current.setSales((current.getQty() * current.getProductPrice()));
                     }
             
                     if (toggle == true)
                     {
                         break;
                     }
                 }
             
                 if (toggle == true)
                 {
                     break;
                 }
             
                 for (int i = 0; i < products_partition_2.size(); i++)
                 {
                     if (products_partition_2.get(i).getProduct_id() == current.getProduct_id())
                     {
                         toggle = true;
                         current.setProductName(products_partition_2.get(i).getProductName());
                         current.setProductPrice(products_partition_2.get(i).getProductPrice());
                         current.setSupplierID(products_partition_2.get(i).getSupplierID());
                         current.setStoreName(products_partition_2.get(i).getStoreName());
                         current.setSupplierName(products_partition_2.get(i).getSupplierName());
                         current.setStoreID(products_partition_2.get(i).getStoreID());
                         current.setSales((current.getQty() * current.getProductPrice()));
                     }
             
                     if (toggle == true)
                     {
                         break;
                     }
                 }
             
                 if (toggle == true)
                 {
                     break;
                 }
             
                 for (int i = 0; i < products_partition_3.size(); i++)
                 {
                     if (products_partition_3.get(i).getProduct_id() == current.getProduct_id())
                     {
                         toggle = true;
                         current.setProductName(products_partition_3.get(i).getProductName());
                         current.setProductPrice(products_partition_3.get(i).getProductPrice());
                         current.setSupplierID(products_partition_3.get(i).getSupplierID());
                         current.setStoreName(products_partition_3.get(i).getStoreName());
                         current.setSupplierName(products_partition_3.get(i).getSupplierName());
                         current.setStoreID(products_partition_3.get(i).getStoreID());
                         current.setSales((current.getQty() * current.getProductPrice()));
                     }
             
                     if (toggle == true)
                     {
                         break;
                     }
                 }
             
                 if (toggle == true)
                 {
                     break;
                 }
             
                 for (int i = 0; i < products_partition_4.size(); i++)
                 {
                     if (products_partition_4.get(i).getProduct_id() == current.getProduct_id())
                     {
                         toggle = true;
                         current.setProductName(products_partition_4.get(i).getProductName());
                         current.setProductPrice(products_partition_4.get(i).getProductPrice());
                         current.setSupplierID(products_partition_4.get(i).getSupplierID());
                         current.setStoreName(products_partition_4.get(i).getStoreName());
                         current.setSupplierName(products_partition_4.get(i).getSupplierName());
                         current.setStoreID(products_partition_4.get(i).getStoreID());
                         current.setSales((current.getQty() * current.getProductPrice()));
                     }
             
                     if (toggle == true)
                     {
                         break;
                     }
                 }
             
                 if (toggle == true)
                 {
                     break;
                 }
                 
                 toggle = true;
             }
 
             // Generate a CSV line from the current transaction
 
             output_lines ++ ;
 
             String csvLine = String.join(",",
                 current.getName(),
                 String.valueOf(current.getCustomer__id()),     
                 current.getGender(),                           
                 String.valueOf(current.getOrder_id()),
                 String.valueOf(current.time__id()),        
                 current.getOrder_date(),                       
                 String.valueOf(current.getProduct_id()),       
                 String.valueOf(current.getQty()),              
                 current.getProductName(),                      
                 "$" + String.valueOf(current.getProductPrice()),     
                 String.valueOf(current.getSupplierID()),       
                 current.getSupplierName(),                     
                 String.valueOf(current.getStoreID()),          
                 current.getStoreName(),                        
                 "$" + String.valueOf(current.getSales()),            
                 current.getCurrentTime().toString()            
             );
 
             writer.write(csvLine);
             writer.newLine();
             
             queue.poll();
 
             line = br.readLine();
 
             if (line != null)
             {
                 String[] columns = line.split(",");
                 queue.offer(new Combined_Transaction(Integer.parseInt(columns[0]), columns[1], Integer.parseInt(columns[2]), Integer.parseInt(columns[3]), Integer.parseInt(columns[4]), Integer.parseInt(columns[5])));
             }
         }
         
         br.close();
         writer.close();
 
         System.out.println("Operations Successful! " + output_lines + " lines written.");
     }
 }