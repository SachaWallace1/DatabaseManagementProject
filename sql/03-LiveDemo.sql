-- Show Create for all Tables (Explain keys, data types, and constraints)
SHOW CREATE TABLE stores;
SHOW CREATE TABLE products;
SHOW CREATE TABLE employees;
SHOW CREATE TABLE inventory;
SHOW CREATE TABLE transactions;
SHOW CREATE TABLE transactions_products;

-- Select Count
SELECT COUNT(*) from stores;
SELECT COUNT(*) from products;
SELECT COUNT(*) from employees;
SELECT COUNT(*) from  inventory;
SELECT COUNT(*) from  transactions;
SELECT COUNT(*) from transactions_products;
-- Sample rows
SELECT * from stores WHERE Store_ID = 1;
SELECT * from employees WHERE Store_ID = 1;
SELECT * from transactions WHERE Employee_ID = 1;

-- Report queries
-- Select all transactions for each store, count and sum their amounts, return sorted by revenue.
SELECT s.Store_ID, s.City, COUNT(t.Transaction_ID) as Transaction_Count, SUM(t.Total_Amount) AS Total_Revenue
FROM stores s
JOIN employees e ON s.Store_ID = e.Store_ID
JOIN transactions t ON e.Employee_ID = t.Employee_ID
GROUP BY s.Store_ID
ORDER BY Total_Revenue;

-- Before and After: INSERT, UPDATE, DELETE
-- Insert:
SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';

INSERT INTO products (Product_Name, Price) VALUES ('Pumpkin Costume', 19.99);

SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';
-- UPDATE
SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';

UPDATE products SET Price = 15.99 WHERE Product_Name = 'Pumpkin Costume'; 

SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';
-- DELETE
SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';

DELETE FROM products WHERE Product_Name = 'Pumpkin Costume';

SELECT * FROM products WHERE Product_Name = 'Pumpkin Costume';

-- Failed Operation 
-- Rule: Employees can process from 0 to N Transactions, meanwhile Transactions must be processed by just 1 Employee.
-- Fails the foreign key constraint as the employee with ID 9999 does not exist. 
INSERT INTO transactions (Employee_ID, Total_Amount, Transaction_Date_Time)
VALUES (9999, 100, '2026-12-02 12:00:00');