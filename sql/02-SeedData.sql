-- 1. Stores (10 rows, IDs 1-10)
INSERT INTO stores (Street_Address, City, State, Zip_Code, Lease_Start_Date, Lease_End_Date) VALUES
('825 Dulaney Valley Rd', 'Towson', 'MD', '21204', '2026-08-15', '2026-11-15'),
('10300 Little Patuxent Pkwy', 'Columbia', 'MD', '21044', '2026-08-20', '2026-11-10'),
('2080 York Rd', 'Timonium', 'MD', '21093', '2026-09-01', '2026-11-05'),
('8200 Perry Hall Blvd', 'White Marsh', 'MD', '21236', '2026-08-25', '2026-11-12'),
('19710 Germantown Rd', 'Germantown', 'MD', '20874', '2026-08-18', '2026-11-08'),
('1600 Rockville Pike', 'Rockville', 'MD', '20852', '2026-08-22', '2026-11-14'),
('2002 Annapolis Mall Rd', 'Annapolis', 'MD', '21401', '2026-09-01', '2026-11-10'),
('5500 Buckeystown Pike', 'Frederick', 'MD', '21703', '2026-08-28', '2026-11-09'),
('11160 Veirs Mill Rd', 'Wheaton', 'MD', '20902', '2026-08-15', '2026-11-12'),
('10300 Reisterstown Rd', 'Owings Mills', 'MD', '21117', '2026-08-30', '2026-11-11');

-- 2. Products (10 rows, IDs 1-10)
INSERT INTO products (Product_Name, Price) VALUES
('Scream Costume', 59.99),
('12-Foot Skeleton Animatronic', 299.99),
('LED Fog Machine', 44.99),
('Vampire Fangs Kit', 12.50),
('Witch Hat & Broom Set', 24.99),
('Cobweb Stretch Pack', 6.99),
('Haunted Doll Prop', 79.99),
('Glow-in-the-Dark Face Paint', 9.99),
('Inflatable Grim Reaper', 119.99),
('Spooky Sound Effects Box', 19.99);

-- 3. Employees (12 rows, IDs 1-12)
INSERT INTO employees (Store_ID, First_Name, Last_Name, Hourly_Rate) VALUES
(1, 'Maya', 'Patel', 16.50),
(1, 'Marcus', 'Vance', 18.00),
(2, 'Elena', 'Rostova', 17.25),
(2, 'Devon', 'Brooks', 15.75),
(3, 'Chloe', 'Kim', 16.00),
(4, 'Jordan', 'Reyes', 19.50),
(5, 'Liam', 'OConnor', 16.75),
(6, 'Sofia', 'Alvarez', 18.50),
(7, 'Noah', 'Carter', 17.00),
(8, 'Ava', 'Jenkins', 16.25),
(9, 'Ethan', 'Wu', 17.50),
(10, 'Zoe', 'Bennett', 15.50);

-- 4. Inventory (Composite PK: Store_ID, Product_ID)
INSERT INTO inventory (Store_ID, Product_ID, Quantity_In_Stock) VALUES
(1, 1, 25), (1, 2, 3),  (1, 3, 14), (1, 4, 40), (1, 5, 18), (1, 6, 60),
(2, 1, 12), (2, 2, 0),  (2, 6, 45), (2, 7, 8),  (2, 8, 30),
(3, 3, 10), (3, 4, 22), (3, 5, 0),  (3, 8, 19),
(4, 2, 2),  (4, 6, 50), (4, 7, 6),  (4, 8, 15),
(5, 9, 7),  (5, 10, 20), (5, 1, 14),
(6, 1, 18), (6, 5, 12), (6, 10, 0),
(7, 3, 9),  (7, 6, 35), (7, 9, 4),
(8, 4, 28), (8, 9, 5),  (8, 2, 1),
(9, 7, 11), (9, 8, 25), (9, 10, 16),
(10, 1, 10), (10, 6, 40), (10, 9, 0);

-- 5. Transactions (12 rows, IDs 1-12)
INSERT INTO transactions (Employee_ID, Total_Amount, Transaction_Date_Time) VALUES
(1,  84.99,  '2026-10-05 14:22:10'),
(1,  344.98, '2026-10-12 16:45:00'),
(2,  70.95,  '2026-10-18 11:10:35'),
(3,  99.97,  '2026-10-20 18:05:12'),
(3,  133.96, '2026-10-25 13:30:00'),
(5,  132.45, '2026-10-28 19:15:44'),
(6,  414.93, '2026-10-30 20:02:19'),
(7,  159.97, '2026-10-14 12:15:00'),
(8,  104.97, '2026-10-19 15:40:22'),
(9,  72.95,  '2026-10-22 17:05:10'),
(10,  264.98, '2026-10-26 14:50:30'),
(11,  129.95, '2026-10-29 18:30:45');

-- 6. Transactions_Products (Composite PK: Transaction_ID, Product_ID)
INSERT INTO transactions_products (Transaction_ID, Product_ID, Quantity_Sold) VALUES
(1, 1, 1), (1, 4, 2),
(2, 2, 1), (2, 3, 1),
(3, 5, 2), (3, 6, 3),
(4, 7, 1), (4, 8, 2),
(5, 1, 2), (5, 6, 2),
(6, 3, 2), (6, 4, 1), (6, 8, 3),
(7, 2, 1), (7, 7, 1), (7, 6, 5),
(8, 9, 1), (8, 10, 2),
(9, 1, 1), (9, 5, 1), (9, 10, 1),
(10, 3, 1), (10, 6, 4),
(11, 9, 2), (11, 4, 2),
(12, 7, 1), (12, 8, 3), (12, 10, 1);