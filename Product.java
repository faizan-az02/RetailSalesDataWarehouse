public class Product {
    private int product_id;
    private String productName;
    private float productPrice;
    private int supplierID;
    private String supplierName;
    private int storeID;
    private String storeName;


    public Product(int product_id, String productName, float productPrice, int supplierID, 
                   String supplierName, int storeID, String storeName) {
        this.product_id = product_id;
        this.productName = productName;
        this.productPrice = productPrice;
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.storeID = storeID;
        this.storeName = storeName;
    }

    public int getProduct_id() {
        return product_id;
    }

    public String getProductName() {
        return productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public int getSupplierID() {
        return supplierID;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public int getStoreID() {
        return storeID;
    }

    public String getStoreName() {
        return storeName;
    }

    @Override
    public String toString() {
        return "ID = " + product_id + 
               " Name = " + productName + 
               " Price = " + productPrice + 
               " SupplierID = " + supplierID + 
               " SupplierName = " + supplierName + 
               " StoreID = " + storeID + 
               " StoreName = " + storeName;
    }
}
