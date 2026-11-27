CREATE DATABASE AgroMarketDB;

USE AgroMarketDB;

SHOW DATABASES;

CREATE TABLE Farm (
    FarmID INT AUTO_INCREMENT PRIMARY KEY,
    FarmName VARCHAR(100) NOT NULL,
    Region VARCHAR(100) NOT NULL,
    OwnerName VARCHAR(100) NOT NULL
);

SHOW TABLES;

CREATE TABLE Buyer (
    BuyerID INT AUTO_INCREMENT PRIMARY KEY,
    BusinessName VARCHAR(100) NOT NULL,
    ContactEmail VARCHAR(100) NOT NULL,
    City VARCHAR(100) NOT NULL
);
SHOW TABLES;

CREATE TABLE Produce (
    ProduceID INT AUTO_INCREMENT PRIMARY KEY,
    FarmID INT NOT NULL,
    CropName VARCHAR(80),
    QuantityKg DECIMAL(10,2) CHECK (QuantityKg >= 0),
    PricePerKg DECIMAL(10,2),
    HarvestDate DATE,
    BestBeforeDate DATE,
    FOREIGN KEY (FarmID) REFERENCES Farm(FarmID)
);

SHOW TABLES;

CREATE TABLE `Order` (
    OrderID INT AUTO_INCREMENT PRIMARY KEY,
    BuyerID INT NOT NULL,
    OrderDate DATE,
    Status VARCHAR(20) DEFAULT 'Placed',
    TotalAmount DECIMAL(10,2),
    FOREIGN KEY (BuyerID) REFERENCES Buyer(BuyerID)
);

SHOW TABLES;

CREATE TABLE OrderItem (
    OrderItemID INT AUTO_INCREMENT PRIMARY KEY,
    OrderID INT NOT NULL,
    ProduceID INT NOT NULL,
    QuantityKg DECIMAL(10,2) CHECK (QuantityKg > 0),
    FOREIGN KEY (OrderID) REFERENCES `Order`(OrderID),
    FOREIGN KEY (ProduceID) REFERENCES Produce(ProduceID)
);

SHOW TABLES;

CREATE TABLE DeliveryRoute (
    RouteID INT AUTO_INCREMENT PRIMARY KEY,
    FarmID INT NOT NULL,
    BuyerID INT NOT NULL,
    DistanceKm DECIMAL(8,2),
    EstimatedHours DECIMAL(5,2),
    FOREIGN KEY (FarmID) REFERENCES Farm(FarmID),
    FOREIGN KEY (BuyerID) REFERENCES Buyer(BuyerID)
);

SHOW TABLES;


USE AgroMarketDB;

SHOW TABLES;


DESCRIBE Farm;


INSERT INTO Farm (FarmName, Region, OwnerName)
VALUES
('Green Valley Farm', 'Chennai', 'Ravi'),
('Sunrise Farm', 'Madurai', 'Kumar'),
('Fresh Fields', 'Coimbatore', 'Arun'),
('Golden Harvest', 'Salem', 'Suresh'),
('Nature Farm', 'Trichy', 'Priya'),
('Organic Garden', 'Erode', 'Vijay'),
('Happy Farm', 'Thanjavur', 'Meena'),
('Green Earth Farm', 'Vellore', 'Karthik'),
('Royal Farm', 'Tirunelveli', 'Divya'),
('Agro Fresh Farm', 'Dindigul', 'Manoj');


SELECT * FROM Farm;


INSERT INTO Buyer (BusinessName, ContactEmail, City)
VALUES
('Fresh Mart', 'freshmart@gmail.com', 'Chennai'),
('Green Stores', 'greenstores@gmail.com', 'Madurai'),
('Daily Needs', 'dailyneeds@gmail.com', 'Coimbatore'),
('Agro Traders', 'agrotraders@gmail.com', 'Salem'),
('City Supermarket', 'citysuper@gmail.com', 'Trichy'),
('Farm Direct', 'farmdirect@gmail.com', 'Erode'),
('Organic World', 'organicworld@gmail.com', 'Thanjavur'),
('Food Basket', 'foodbasket@gmail.com', 'Vellore'),
('Nature Foods', 'naturefoods@gmail.com', 'Dindigul'),
('Fresh Choice', 'freshchoice@gmail.com', 'Tirunelveli');


SELECT * FROM Buyer;


INSERT INTO Produce
(FarmID, CropName, QuantityKg, PricePerKg, HarvestDate, BestBeforeDate)
VALUES
(1, 'Rice', 500, 45, '2026-11-10', '2027-05-10'),
(2, 'Tomato', 200, 30, '2026-11-15', '2026-11-25'),
(3, 'Potato', 300, 25, '2026-11-12', '2026-12-12'),
(4, 'Onion', 400, 35, '2026-11-11', '2027-01-11'),
(5, 'Carrot', 150, 40, '2026-11-14', '2026-12-14'),
(6, 'Mango', 100, 60, '2026-11-16', '2026-11-26'),
(7, 'Banana', 250, 20, '2026-11-13', '2026-11-23'),
(8, 'Wheat', 600, 32, '2026-11-09', '2027-05-09'),
(9, 'Beans', 180, 50, '2026-11-15', '2026-11-30'),
(10, 'Cabbage', 220, 28, '2026-11-16', '2026-12-01');

SELECT * FROM Produce;


INSERT INTO `Order`
(BuyerID, OrderDate, Status, TotalAmount)
VALUES
(1, '2026-11-17', 'Placed', 22500),
(2, '2026-11-17', 'Confirmed', 6000),
(3, '2026-11-18', 'Delivered', 7500),
(4, '2026-11-18', 'Placed', 14000),
(5, '2026-11-19', 'Confirmed', 6000),
(6, '2026-11-19', 'Delivered', 6000),
(7, '2026-11-20', 'Placed', 5000),
(8, '2026-11-20', 'Confirmed', 19200),
(9, '2026-11-21', 'Placed', 9000),
(10, '2026-11-21', 'Delivered', 6160);

SELECT * FROM `Order`;


INSERT INTO OrderItem
(OrderID, ProduceID, QuantityKg)
VALUES
(1, 1, 100),
(2, 2, 50),
(3, 3, 100),
(4, 4, 200),
(5, 5, 75),
(6, 6, 50),
(7, 7, 100),
(8, 8, 300),
(9, 9, 80),
(10, 10, 120);

SELECT * FROM OrderItem;


INSERT INTO DeliveryRoute
(FarmID, BuyerID, DistanceKm, EstimatedHours)
VALUES
(1, 1, 15.5, 0.5),
(2, 2, 25.0, 1.0),
(3, 3, 40.0, 1.5),
(4, 4, 55.0, 2.0),
(5, 5, 30.0, 1.2),
(6, 6, 65.0, 2.5),
(7, 7, 20.0, 0.8),
(8, 8, 75.0, 3.0),
(9, 9, 45.0, 1.8),
(10, 10, 35.0, 1.4);

SELECT * FROM DeliveryRoute;


SELECT 'Farm' AS TableName, COUNT(*) AS TotalRecords FROM Farm
UNION ALL
SELECT 'Buyer', COUNT(*) FROM Buyer
UNION ALL
SELECT 'Produce', COUNT(*) FROM Produce
UNION ALL
SELECT 'Order', COUNT(*) FROM `Order`
UNION ALL
SELECT 'OrderItem', COUNT(*) FROM OrderItem
UNION ALL
SELECT 'DeliveryRoute', COUNT(*) FROM DeliveryRoute;


INSERT INTO Produce
(FarmID, CropName, QuantityKg, PricePerKg, HarvestDate, BestBeforeDate)
VALUES
(999, 'Test Rice', 100, 40, '2026-11-22', '2027-01-22');INSERT INTO Produce
(FarmID, CropName, QuantityKg, PricePerKg, HarvestDate, BestBeforeDate)
VALUES
(999, 'Test Rice', 100, 40, '2026-11-22', '2027-01-22');

CHECK (QuantityKg >= 0)



INSERT INTO Produce
(FarmID, CropName, QuantityKg, PricePerKg, HarvestDate, BestBeforeDate)
VALUES
(1, 'Test Wheat', -50, 40, '2026-11-22', '2027-01-22');

SHOW CREATE TABLE Produce;

INSERT INTO Produce
(FarmID, CropName, QuantityKg, PricePerKg, HarvestDate, BestBeforeDate)
VALUES
(1, 'Test Wheat', -50, 40, '2026-11-22', '2027-01-22');


SHOW DATABASES;


USE agromarketdb;
SHOW TABLES;


DESCRIBE produce;


DESCRIBE orders;

SHOW TABLES;

DESCRIBE `order`;


DESCRIBE orderitem;

DESCRIBE farm;

DESCRIBE buyer;


DESCRIBE deliveryroute;

SHOW TABLES;



DESCRIBE produce;
DESCRIBE farm;
DESCRIBE buyer;
DESCRIBE orderitem;
DESCRIBE deliveryroute;
DESCRIBE `order`;


USE agromarketdb;

SELECT * FROM farm WHERE FarmID = 11;

SELECT * FROM farm WHERE FarmID = 11;