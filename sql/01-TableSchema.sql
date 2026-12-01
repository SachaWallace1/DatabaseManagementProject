DROP DATABASE IF EXISTS spirit_halloween;
CREATE DATABASE spirit_halloween;
USE spirit_halloween;

CREATE TABLE stores (
    Store_ID INT AUTO_INCREMENT NOT NULL,
    Street_Address VARCHAR(255) NOT NULL, 
    City VARCHAR(100) NOT NULL,
    State VARCHAR(2) NOT NULL,
    Zip_Code VARCHAR(10) NOT NULL,
    Lease_Start_Date DATE NOT NULL,
    Lease_End_Date DATE NOT NULL,
    PRIMARY KEY (Store_ID),
    CONSTRAINT check_valid_date CHECK (Lease_End_Date > Lease_Start_Date)
);

CREATE TABLE products (
    Product_ID INT AUTO_INCREMENT NOT NULL,
    Product_Name VARCHAR(100) NOT NULL,
    Price DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (Product_ID),
    CONSTRAINT check_positive_price CHECK (Price >= 0)
);

CREATE TABLE employees (
    Employee_ID INT AUTO_INCREMENT NOT NULL,
    Store_ID INT NOT NULL,
    First_Name VARCHAR(50) NOT NULL,
    Last_Name VARCHAR(50) NOT NULL,
    Hourly_Rate DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (Employee_ID),
    CONSTRAINT fk_employee_store
        FOREIGN KEY (Store_ID) REFERENCES stores(Store_ID)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT check_positive_pay_rate CHECK (Hourly_Rate > 0)
);

CREATE TABLE transactions (
    Transaction_ID INT AUTO_INCREMENT NOT NULL,
    Employee_ID INT NOT NULL,
    Store_ID INT NOT NULL,
    Total_Amount DECIMAL(10, 2) NOT NULL,
    Transaction_Date_Time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (Transaction_ID),
    CONSTRAINT fk_transaction_employee
        FOREIGN KEY (Employee_ID) REFERENCES employees(Employee_ID)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_transaction_store
        FOREIGN KEY (Store_ID) REFERENCES stores(Store_ID)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT check_positive_total CHECK (Total_Amount >= 0)
);

CREATE TABLE inventory (
    Store_ID INT NOT NULL,
    Product_ID INT NOT NULL,
    Quantity_In_Stock INT NOT NULL DEFAULT 0,
    PRIMARY KEY (Store_ID, Product_ID),
    CONSTRAINT fk_inventory_store
        FOREIGN KEY (Store_ID) REFERENCES stores(Store_ID)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_inventory_product
        FOREIGN KEY (Product_ID) REFERENCES products(Product_ID)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT check_positive_stock_quantity CHECK (Quantity_In_Stock >= 0)
);

CREATE TABLE transactions_products (
    Transaction_ID INT NOT NULL,
    Product_ID INT NOT NULL,
    Quantity_Sold INT NOT NULL,
    PRIMARY KEY (Transaction_ID, Product_ID),
    CONSTRAINT fk_transactions_products_transaction
        FOREIGN KEY (Transaction_ID) REFERENCES transactions(Transaction_ID)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_transactions_products_product
        FOREIGN KEY (Product_ID) REFERENCES products(Product_ID)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT check_positive_quantity_sold CHECK (Quantity_Sold > 0)
);