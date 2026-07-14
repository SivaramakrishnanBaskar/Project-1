-- StayNest Database Schema
-- Run this in MySQL Workbench before starting the app

CREATE DATABASE IF NOT EXISTS staynest_db;
USE staynest_db;

CREATE TABLE IF NOT EXISTS User (
    UserID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Role ENUM('GUEST','FRONTDESK','HOUSEKEEPING','FBMANAGER','REVENUEMANAGER','ADMIN') NOT NULL,
    Email VARCHAR(150) UNIQUE NOT NULL,
    Phone VARCHAR(20),
    PropertyID INT,
    Password VARCHAR(255),
    Status ENUM('ACTIVE','INACTIVE') DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS AuditLog (
    AuditID INT AUTO_INCREMENT PRIMARY KEY,
    UserID INT,
    Action VARCHAR(50),
    EntityType VARCHAR(50),
    Timestamp DATETIME DEFAULT NOW(),
    FOREIGN KEY (UserID) REFERENCES User(UserID)
);

CREATE TABLE IF NOT EXISTS RoomType (
    RoomTypeID INT AUTO_INCREMENT PRIMARY KEY,
    Name ENUM('STANDARD','DELUXE','SUITE','VILLA') NOT NULL,
    BedConfiguration VARCHAR(100),
    MaxOccupancy INT,
    BaseRate DECIMAL(10,2),
    AmenitiesList TEXT,
    Status ENUM('ACTIVE','INACTIVE') DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS Room (
    RoomID INT AUTO_INCREMENT PRIMARY KEY,
    RoomNumber VARCHAR(10) UNIQUE NOT NULL,
    Floor INT,
    RoomTypeID INT,
    PropertyID INT,
    Status ENUM('AVAILABLE','OCCUPIED','CLEANING','MAINTENANCE','BLOCKED') DEFAULT 'AVAILABLE',
    FOREIGN KEY (RoomTypeID) REFERENCES RoomType(RoomTypeID)
);

CREATE TABLE IF NOT EXISTS RatePlan (
    RatePlanID INT AUTO_INCREMENT PRIMARY KEY,
    RoomTypeID INT,
    Name ENUM('RACK','CORPORATE','SEASONAL','PROMO') NOT NULL,
    PricePerNight DECIMAL(10,2),
    ValidFrom DATE,
    ValidTo DATE,
    MealPlanIncluded BOOLEAN DEFAULT FALSE,
    Status ENUM('ACTIVE','INACTIVE') DEFAULT 'ACTIVE',
    FOREIGN KEY (RoomTypeID) REFERENCES RoomType(RoomTypeID)
);

CREATE TABLE IF NOT EXISTS GuestProfile (
    GuestID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Email VARCHAR(150) UNIQUE NOT NULL,
    Phone VARCHAR(20),
    Nationality VARCHAR(50),
    IDDocumentType VARCHAR(50),
    IDNumber VARCHAR(100),
    PreferencesJSON TEXT,
    LoyaltyTier ENUM('NONE','SILVER','GOLD','PLATINUM') DEFAULT 'NONE',
    Status ENUM('ACTIVE','BLACKLISTED') DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS Reservation (
    ReservationID INT AUTO_INCREMENT PRIMARY KEY,
    GuestID INT,
    RoomTypeID INT,
    RatePlanID INT,
    CheckInDate DATE,
    CheckOutDate DATE,
    Nights INT,
    Adults INT,
    Children INT,
    TotalAmount DECIMAL(10,2),
    BookingChannel ENUM('DIRECT','PHONE','WALKIN') DEFAULT 'DIRECT',
    Status ENUM('CONFIRMED','CHECKEDIN','CHECKEDOUT','CANCELLED','NOSHOW') DEFAULT 'CONFIRMED',
    FOREIGN KEY (GuestID) REFERENCES GuestProfile(GuestID)
);

CREATE TABLE IF NOT EXISTS StayRecord (
    StayID INT AUTO_INCREMENT PRIMARY KEY,
    ReservationID INT UNIQUE,
    GuestID INT,
    AssignedRoomID INT,
    ActualCheckIn DATETIME,
    ActualCheckOut DATETIME,
    FolioBalance DECIMAL(10,2) DEFAULT 0.00,
    Status ENUM('ACTIVE','CHECKEDOUT') DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS FolioItem (
    FolioItemID INT AUTO_INCREMENT PRIMARY KEY,
    StayID INT,
    ChargeType ENUM('ROOMRENT','FBCHARGE','LAUNDRY','SPA','TAX','DISCOUNT'),
    Description VARCHAR(200),
    Amount DECIMAL(10,2),
    PostedDate DATETIME DEFAULT NOW(),
    PostedBy INT,
    FOREIGN KEY (StayID) REFERENCES StayRecord(StayID)
);

CREATE TABLE IF NOT EXISTS HousekeepingTask (
    TaskID INT AUTO_INCREMENT PRIMARY KEY,
    RoomID INT,
    TaskType ENUM('CHECKOUT','STAYOVERSERVICE','TURNDOWN','DEEPCLEAN'),
    AssignedToID INT,
    AssignedDate DATE,
    CompletedAt DATETIME,
    Status ENUM('PENDING','INPROGRESS','DONE','SKIPPED') DEFAULT 'PENDING'
);

CREATE TABLE IF NOT EXISTS MaintenanceRequest (
    RequestID INT AUTO_INCREMENT PRIMARY KEY,
    RoomID INT,
    ReportedBy INT,
    IssueDescription TEXT,
    Priority ENUM('LOW','MEDIUM','HIGH','URGENT'),
    RaisedDate DATE DEFAULT (CURDATE()),
    ResolvedDate DATE,
    Status ENUM('OPEN','INPROGRESS','RESOLVED','DEFERRED') DEFAULT 'OPEN'
);

CREATE TABLE IF NOT EXISTS MenuItem (
    MenuItemID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(150) NOT NULL,
    Category ENUM('BREAKFAST','MAINCOURSE','BEVERAGE','DESSERT'),
    Price DECIMAL(10,2),
    IsAvailable BOOLEAN DEFAULT TRUE,
    DietaryTags VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS FBOrder (
    OrderID INT AUTO_INCREMENT PRIMARY KEY,
    StayID INT,
    TableNumber VARCHAR(20),
    OrderType ENUM('DINEIN','INROOMDINING','TAKEAWAY'),
    ItemsJSON TEXT,
    TotalAmount DECIMAL(10,2),
    OrderTime DATETIME DEFAULT NOW(),
    Status ENUM('PLACED','PREPARING','SERVED','BILLED','CANCELLED') DEFAULT 'PLACED'
);

CREATE TABLE IF NOT EXISTS DiningReservation (
    DiningResID INT AUTO_INCREMENT PRIMARY KEY,
    GuestID INT,
    StayID INT,
    RestaurantOutlet VARCHAR(100),
    Date DATE,
    Time TIME,
    Covers INT,
    Status ENUM('CONFIRMED','SEATED','COMPLETED','CANCELLED','NOSHOW') DEFAULT 'CONFIRMED'
);

CREATE TABLE IF NOT EXISTS HospitalityReport (
    ReportID INT AUTO_INCREMENT PRIMARY KEY,
    Scope VARCHAR(50),
    Metrics TEXT,
    GeneratedDate DATETIME DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS Notification (
    NotificationID INT AUTO_INCREMENT PRIMARY KEY,
    UserID INT,
    Message TEXT,
    Category ENUM('RESERVATION','FRONTDESK','HOUSEKEEPING','FB','REVENUE'),
    Status ENUM('UNREAD','READ','DISMISSED') DEFAULT 'UNREAD',
    CreatedDate DATETIME DEFAULT NOW()
);

-- ===================== SEED DATA =====================

-- Seed Users (passwords will be set via API - raw BCrypt hash of 'password123')
INSERT INTO User (Name, Role, Email, Phone, PropertyID, Password, Status) VALUES
('Admin User',      'ADMIN',          'admin@staynest.com',    '9000000001', 1, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKNGv2J8Gkb5rVAJOkGI6h/pVS7i', 'ACTIVE'),
('Front Desk',      'FRONTDESK',      'frontdesk@staynest.com','9000000002', 1, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKNGv2J8Gkb5rVAJOkGI6h/pVS7i', 'ACTIVE'),
('Housekeeper',     'HOUSEKEEPING',   'hk@staynest.com',       '9000000003', 1, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKNGv2J8Gkb5rVAJOkGI6h/pVS7i', 'ACTIVE'),
('FB Manager',      'FBMANAGER',      'fb@staynest.com',       '9000000004', 1, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKNGv2J8Gkb5rVAJOkGI6h/pVS7i', 'ACTIVE'),
('Revenue Manager', 'REVENUEMANAGER', 'rev@staynest.com',      '9000000005', 1, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKNGv2J8Gkb5rVAJOkGI6h/pVS7i', 'ACTIVE');

-- All seeded users have password: password123

INSERT INTO AuditLog (UserID, Action, EntityType) VALUES (1,'CREATE','User'),(1,'UPDATE','Room'),(2,'CHECKIN','Reservation');

INSERT INTO RoomType (Name, BedConfiguration, MaxOccupancy, BaseRate, AmenitiesList, Status) VALUES
('STANDARD','1 Queen Bed',2,3000.00,'WiFi, TV, AC','ACTIVE'),
('DELUXE','1 King Bed',2,5000.00,'WiFi, TV, AC, Minibar','ACTIVE'),
('SUITE','2 King Beds',4,10000.00,'WiFi, TV, AC, Minibar, Jacuzzi, Living Room','ACTIVE');

INSERT INTO Room (RoomNumber, Floor, RoomTypeID, PropertyID, Status) VALUES
('101',1,1,1,'AVAILABLE'),('102',1,1,1,'AVAILABLE'),
('201',2,2,1,'AVAILABLE'),('202',2,2,1,'AVAILABLE'),
('301',3,3,1,'AVAILABLE'),('302',3,3,1,'AVAILABLE');

INSERT INTO RatePlan (RoomTypeID, Name, PricePerNight, ValidFrom, ValidTo, MealPlanIncluded, Status) VALUES
(1,'RACK',3000.00,'2025-01-01','2025-12-31',FALSE,'ACTIVE'),
(2,'CORPORATE',4500.00,'2025-01-01','2025-12-31',TRUE,'ACTIVE'),
(3,'SEASONAL',9000.00,'2025-06-01','2025-09-30',TRUE,'ACTIVE');

INSERT INTO GuestProfile (Name, Email, Phone, Nationality, IDDocumentType, IDNumber, LoyaltyTier, Status) VALUES
('Raj Kumar','raj@gmail.com','9111111111','Indian','Passport','P123456','GOLD','ACTIVE'),
('Priya Singh','priya@gmail.com','9222222222','Indian','Aadhar','A987654','SILVER','ACTIVE'),
('John Doe','john@gmail.com','9333333333','American','Passport','US789012','NONE','ACTIVE');

INSERT INTO Reservation (GuestID, RoomTypeID, RatePlanID, CheckInDate, CheckOutDate, Nights, Adults, Children, TotalAmount, BookingChannel, Status) VALUES
(1,1,1,'2025-06-10','2025-06-12',2,2,0,6000.00,'DIRECT','CONFIRMED'),
(2,2,2,'2025-06-11','2025-06-14',3,2,1,13500.00,'PHONE','CONFIRMED'),
(3,3,3,'2025-06-15','2025-06-18',3,2,2,27000.00,'WALKIN','CANCELLED'),
(1,2,2,'2025-05-01','2025-05-03',2,1,0,9000.00,'DIRECT','CHECKEDOUT');

INSERT INTO MenuItem (Name, Category, Price, IsAvailable, DietaryTags) VALUES
('Masala Dosa','BREAKFAST',180.00,TRUE,'Vegetarian'),
('Grilled Chicken','MAINCOURSE',450.00,TRUE,'Non-Veg'),
('Fresh Lime Soda','BEVERAGE',80.00,TRUE,'Vegetarian'),
('Chocolate Lava Cake','DESSERT',250.00,TRUE,'Vegetarian'),
('Paneer Butter Masala','MAINCOURSE',320.00,TRUE,'Vegetarian');

INSERT INTO Notification (UserID, Message, Category, Status) VALUES
(1,'New reservation confirmed for Raj Kumar','RESERVATION','UNREAD'),
(2,'Guest Raj Kumar is checking in today','FRONTDESK','UNREAD'),
(3,'Room 101 needs cleaning','HOUSEKEEPING','UNREAD'),
(4,'New in-room dining order placed','FB','UNREAD'),
(5,'Occupancy has crossed 80%','REVENUE','READ');
