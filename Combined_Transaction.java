import java.time.LocalDateTime;
    
    public class Combined_Transaction {

        private String name;
        private int customer__id;
        private String gender;
        private int order_id;
        private String order_date;
        private int product_id;
        private int qty;
        private String productName;
        private float productPrice;
        private int supplierID;
        private String supplierName;
        private int storeID;
        private String storeName;
        private float sales;
        private LocalDateTime currentTime;
        private int time_id;
    
        // Constructor
        public Combined_Transaction(int order_id, String order_date, int product_id, int qty, int customer__id, int time_id) {
            this.customer__id = customer__id;
            this.order_id = order_id;
            this.order_date = order_date;
            this.product_id = product_id;
            this.time_id = time_id;
            this.qty = qty;
            this.currentTime = LocalDateTime.now();
        }

        public LocalDateTime getCurrentTime() {
            return currentTime;
        }

        public String getName() {
            return name;
        }
    
        public void setName(String name) {
            this.name = name;
        }
    
        public int getCustomer__id() {
            return customer__id;
        }

        public int time__id() {
            return time_id;
        }

        public void time__id(int time_id) {
            this.time_id = time_id;
        }
    
        public void setCustomer__id(int customer__id) {
            this.customer__id = customer__id;
        }
    
        public String getGender() {
            return gender;
        }
    
        public void setGender(String gender) {
            this.gender = gender;
        }
    
        public int getOrder_id() {
            return order_id;
        }
    
        public void setOrder_id(int order_id) {
            this.order_id = order_id;
        }
    
        public String getOrder_date() {
            return order_date;
        }
    
        public void setOrder_date(String order_date) {
            this.order_date = order_date;
        }
    
        public int getProduct_id() {
            return product_id;
        }
    
        public void setProduct_id(int product_id) {
            this.product_id = product_id;
        }
    
        public int getQty() {
            return qty;
        }
    
        public void setQty(int qty) {
            this.qty = qty;
        }
    
        public String getProductName() {
            return productName;
        }
    
        public void setProductName(String productName) {
            this.productName = productName;
        }
    
        public float getProductPrice() {
            return productPrice;
        }
    
        public void setProductPrice(float productPrice) {
            this.productPrice = productPrice;
        }
    
        public int getSupplierID() {
            return supplierID;
        }
    
        public void setSupplierID(int supplierID) {
            this.supplierID = supplierID;
        }
    
        public String getSupplierName() {
            return supplierName;
        }
    
        public void setSupplierName(String supplierName) {
            this.supplierName = supplierName;
        }
    
        public int getStoreID() {
            return storeID;
        }
    
        public void setStoreID(int storeID) {
            this.storeID = storeID;
        }
    
        public String getStoreName() {
            return storeName;
        }
    
        public void setStoreName(String storeName) {
            this.storeName = storeName;
        }

        public float getSales() {
            return sales;
        }
    
        public void setSales(float sales) {
            this.sales = sales;
        }

        public String toString() {
            return "Name = " + name +
                    ", Time ID = " + time_id +
                    ", Customer ID = " + customer__id +
                    ", Gender = " + gender +
                    ", Order ID = " + order_id +
                    ", Order Date = " + order_date +
                    ", Product ID = " + product_id +
                    ", Qty = " + qty +
                    ", Product Name = " + productName +
                    ", Product Price = " + productPrice +
                    ", Supplier ID = " + supplierID +
                    ", Supplier Name='" + supplierName +
                    ", Store ID = " + storeID +
                    ", Store Name = " + storeName +
                    ", Sales = " + sales +
                    ", Current Time = " + currentTime +
                    "";
        }
    
    }
    