-- ============================================================================
-- Dummy Data SQL Script for User System
-- Database: vandanadb
-- ============================================================================
-- This script inserts sample data for testing purposes

-- ============================================================================
-- 1. INSERT ROLES
-- ============================================================================
INSERT INTO role (name, description) VALUES
('ADMIN', 'Administrator with full access'),
('USER', 'Regular user with basic access'),
('MANAGER', 'Manager with limited admin access'),
('GUEST', 'Guest user with read-only access');

-- ============================================================================
-- 2. INSERT COMPANIES
-- ============================================================================
INSERT INTO company (name, industry, registration_number, website, employee_count) VALUES
('Tech Innovations Inc', 'Technology', 'TII-2021-001', 'https://techinnovations.com', 150),
('Global Solutions Ltd', 'Consulting', 'GSL-2019-005', 'https://globalsolutions.com', 250),
('Data Systems Corp', 'IT Services', 'DSC-2020-003', 'https://datasystems.com', 180),
('Cloud Enterprises', 'Cloud Computing', 'CE-2022-007', 'https://cloudenterprises.com', 120),
('Finance Plus Group', 'Financial Services', 'FPG-2018-002', 'https://financeplus.com', 95);

-- ============================================================================
-- 3. INSERT ADDRESSES
-- ============================================================================
INSERT INTO address (street, city, state, country, zip_code, latitude, longitude) VALUES
('123 Main Street', 'New York', 'NY', 'USA', '10001', 40.7128, -74.0060),
('456 Oak Avenue', 'San Francisco', 'CA', 'USA', '94102', 37.7749, -122.4194),
('789 Elm Street', 'Chicago', 'IL', 'USA', '60601', 41.8781, -87.6298),
('321 Pine Road', 'Austin', 'TX', 'USA', '78701', 30.2672, -97.7431),
('654 Maple Drive', 'Seattle', 'WA', 'USA', '98101', 47.6062, -122.3321),
('987 Cedar Lane', 'Boston', 'MA', 'USA', '02101', 42.3601, -71.0589),
('159 Birch Court', 'Denver', 'CO', 'USA', '80202', 39.7392, -104.9903),
('753 Spruce Path', 'Miami', 'FL', 'USA', '33101', 25.7617, -80.1918),
('321 Walnut Street', 'Los Angeles', 'CA', 'USA', '90001', 34.0522, -118.2437),
('654 Ash Avenue', 'Portland', 'OR', 'USA', '97201', 45.5152, -122.6784),
('987 Juniper Road', 'Atlanta', 'GA', 'USA', '30303', 33.7490, -84.3880),
('147 Hickory Lane', 'Houston', 'TX', 'USA', '77001', 29.7604, -95.3698),
('258 Chestnut Drive', 'Phoenix', 'AZ', 'USA', '85001', 33.4484, -112.0742),
('369 Dogwood Court', 'Philadelphia', 'PA', 'USA', '19101', 39.9526, -75.1652),
('741 Sycamore Street', 'Dallas', 'TX', 'USA', '75201', 32.7767, -96.7970);

-- ============================================================================
-- 4. INSERT USERS
-- ============================================================================
INSERT INTO users (first_name, last_name, email, password, age, active, gender, company_id, address_id, created_at) VALUES
('John', 'Doe', 'john.doe@example.com', 'hashed_password_1', 32, true, 'MALE', 1, 1, NOW()),
('Jane', 'Smith', 'jane.smith@example.com', 'hashed_password_2', 28, true, 'FEMALE', 1, 2, NOW()),
('Michael', 'Johnson', 'michael.johnson@example.com', 'hashed_password_3', 45, true, 'MALE', 2, 3, NOW()),
('Emily', 'Williams', 'emily.williams@example.com', 'hashed_password_4', 26, true, 'FEMALE', 2, 4, NOW()),
('David', 'Brown', 'david.brown@example.com', 'hashed_password_5', 35, true, 'MALE', 3, 5, NOW()),
('Sarah', 'Davis', 'sarah.davis@example.com', 'hashed_password_6', 30, true, 'FEMALE', 3, 6, NOW()),
('Robert', 'Miller', 'robert.miller@example.com', 'hashed_password_7', 50, true, 'MALE', 4, 7, NOW()),
('Lisa', 'Wilson', 'lisa.wilson@example.com', 'hashed_password_8', 29, true, 'FEMALE', 4, 8, NOW()),
('James', 'Moore', 'james.moore@example.com', 'hashed_password_9', 38, true, 'MALE', 5, 9, NOW()),
('Patricia', 'Taylor', 'patricia.taylor@example.com', 'hashed_password_10', 33, true, 'FEMALE', 5, 10, NOW()),
('William', 'Anderson', 'william.anderson@example.com', 'hashed_password_11', 41, true, 'MALE', 1, 11, NOW()),
('Jennifer', 'Thomas', 'jennifer.thomas@example.com', 'hashed_password_12', 27, true, 'FEMALE', 2, 12, NOW()),
('Richard', 'Jackson', 'richard.jackson@example.com', 'hashed_password_13', 48, false, 'MALE', 3, 13, NOW()),
('Barbara', 'White', 'barbara.white@example.com', 'hashed_password_14', 31, true, 'FEMALE', 4, 14, NOW()),
('Joseph', 'Harris', 'joseph.harris@example.com', 'hashed_password_15', 36, true, 'MALE', 5, 15, NOW());

-- ============================================================================
-- 5. INSERT USER_ROLES (ManyToMany Relationships)
-- ============================================================================
-- User 1 (John Doe) - ADMIN
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);

-- User 2 (Jane Smith) - USER
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);

-- User 3 (Michael Johnson) - MANAGER
INSERT INTO user_roles (user_id, role_id) VALUES (3, 3);

-- User 4 (Emily Williams) - USER, MANAGER
INSERT INTO user_roles (user_id, role_id) VALUES (4, 2), (4, 3);

-- User 5 (David Brown) - ADMIN, USER
INSERT INTO user_roles (user_id, role_id) VALUES (5, 1), (5, 2);

-- User 6 (Sarah Davis) - USER
INSERT INTO user_roles (user_id, role_id) VALUES (6, 2);

-- User 7 (Robert Miller) - MANAGER
INSERT INTO user_roles (user_id, role_id) VALUES (7, 3);

-- User 8 (Lisa Wilson) - USER, MANAGER
INSERT INTO user_roles (user_id, role_id) VALUES (8, 2), (8, 3);

-- User 9 (James Moore) - ADMIN
INSERT INTO user_roles (user_id, role_id) VALUES (9, 1);

-- User 10 (Patricia Taylor) - USER
INSERT INTO user_roles (user_id, role_id) VALUES (10, 2);

-- User 11 (William Anderson) - MANAGER, USER
INSERT INTO user_roles (user_id, role_id) VALUES (11, 3), (11, 2);

-- User 12 (Jennifer Thomas) - USER
INSERT INTO user_roles (user_id, role_id) VALUES (12, 2);

-- User 13 (Richard Jackson) - GUEST
INSERT INTO user_roles (user_id, role_id) VALUES (13, 4);

-- User 14 (Barbara White) - USER, MANAGER
INSERT INTO user_roles (user_id, role_id) VALUES (14, 2), (14, 3);

-- User 15 (Joseph Harris) - ADMIN
INSERT INTO user_roles (user_id, role_id) VALUES (15, 1);

-- ============================================================================
-- 6. INSERT USER_PHONE_NUMBERS (ElementCollection)
-- ============================================================================
INSERT INTO user_phone_numbers (user_id, phone_number) VALUES
(1, '+1-555-0101'),
(1, '+1-555-0102'),
(2, '+1-555-0103'),
(3, '+1-555-0104'),
(3, '+1-555-0105'),
(3, '+1-555-0106'),
(4, '+1-555-0107'),
(5, '+1-555-0108'),
(6, '+1-555-0109'),
(6, '+1-555-0110'),
(7, '+1-555-0111'),
(8, '+1-555-0112'),
(9, '+1-555-0113'),
(10, '+1-555-0114'),
(11, '+1-555-0115'),
(12, '+1-555-0116'),
(13, '+1-555-0117'),
(14, '+1-555-0118'),
(15, '+1-555-0119');

-- ============================================================================
-- 7. INSERT ORDERS
-- ============================================================================
INSERT INTO orders (order_number, amount, order_date, status, user_id) VALUES
('ORD-001', 1250.50, '2024-01-15 10:30:00', 'COMPLETED', 1),
('ORD-002', 875.00, '2024-01-20 14:15:00', 'PENDING', 2),
('ORD-003', 2150.75, '2024-01-25 09:45:00', 'SHIPPED', 3),
('ORD-004', 650.25, '2024-02-01 11:20:00', 'COMPLETED', 4),
('ORD-005', 1500.00, '2024-02-05 13:50:00', 'PENDING', 5),
('ORD-006', 920.60, '2024-02-10 15:30:00', 'COMPLETED', 6),
('ORD-007', 3200.00, '2024-02-12 10:00:00', 'SHIPPED', 7),
('ORD-008', 445.30, '2024-02-15 12:45:00', 'PENDING', 8),
('ORD-009', 1875.50, '2024-02-18 09:30:00', 'COMPLETED', 9),
('ORD-010', 750.00, '2024-02-20 14:20:00', 'CANCELLED', 10),
('ORD-011', 2100.00, '2024-02-22 11:00:00', 'SHIPPED', 11),
('ORD-012', 580.75, '2024-02-25 16:30:00', 'PENDING', 12),
('ORD-013', 1320.00, '2024-03-01 10:15:00', 'COMPLETED', 5),
('ORD-014', 2650.50, '2024-03-05 13:40:00', 'SHIPPED', 3),
('ORD-015', 890.25, '2024-03-08 15:50:00', 'COMPLETED', 7),
('ORD-016', 1750.00, '2024-03-10 09:25:00', 'PENDING', 9),
('ORD-017', 645.80, '2024-03-12 12:10:00', 'COMPLETED', 1),
('ORD-018', 2200.00, '2024-03-15 14:45:00', 'SHIPPED', 4),
('ORD-019', 975.50, '2024-03-18 11:30:00', 'PENDING', 6),
('ORD-020', 1450.00, '2024-03-20 10:00:00', 'COMPLETED', 8);

-- ============================================================================
-- SUMMARY OF INSERTED DATA
-- ============================================================================
-- Roles: 4 records
-- Companies: 5 records
-- Addresses: 15 records
-- Users: 15 records
-- User-Roles (Many-to-Many): 15 records
-- Phone Numbers: 19 records
-- Orders: 20 records
-- ============================================================================

