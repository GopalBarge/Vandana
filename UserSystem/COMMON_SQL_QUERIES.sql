-- ============================================================================
-- Common SQL Queries for Testing
-- User System Application
-- ============================================================================

-- ============================================================================
-- 1. USER QUERIES
-- ============================================================================

-- Get all users with company details
SELECT u.id, u.first_name, u.last_name, u.email, u.age, u.active, u.gender,
       c.name as company_name, c.industry
FROM users u
LEFT JOIN company c ON u.company_id = c.id
ORDER BY u.id;

-- Get active users only
SELECT u.id, u.first_name, u.last_name, u.email, c.name as company
FROM users u
LEFT JOIN company c ON u.company_id = c.id
WHERE u.active = true
ORDER BY u.id;

-- Get user details with address
SELECT u.id, u.first_name, u.last_name, u.email,
       CONCAT(a.street, ', ', a.city, ', ', a.state, ' ', a.zip_code) as full_address
FROM users u
LEFT JOIN address a ON u.id = (SELECT user_id FROM users WHERE address_id = a.id)
ORDER BY u.id;

-- Get users by company
SELECT u.id, u.first_name, u.last_name, c.name as company
FROM users u
LEFT JOIN company c ON u.company_id = c.id
WHERE c.name = 'Tech Innovations Inc'
ORDER BY u.first_name;

-- Get users by age range
SELECT id, first_name, last_name, age, CASE
  WHEN age < 30 THEN 'Young Professional'
  WHEN age BETWEEN 30 AND 40 THEN 'Mid-Career'
  ELSE 'Senior Professional'
END as career_stage
FROM users
ORDER BY age;

-- ============================================================================
-- 2. ROLE & PERMISSION QUERIES
-- ============================================================================

-- Get all roles
SELECT id, name, description FROM role ORDER BY id;

-- Get users by role
SELECT u.id, u.first_name, u.last_name, r.name as role
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN role r ON ur.role_id = r.id
ORDER BY r.name, u.first_name;

-- Get users with multiple roles
SELECT u.id, u.first_name, u.last_name, GROUP_CONCAT(r.name SEPARATOR ', ') as roles
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN role r ON ur.role_id = r.id
GROUP BY u.id
HAVING COUNT(r.id) > 1
ORDER BY u.first_name;

-- Get ADMIN users
SELECT u.id, u.first_name, u.last_name, u.email
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN role r ON ur.role_id = r.id
WHERE r.name = 'ADMIN'
ORDER BY u.first_name;

-- Count users per role
SELECT r.name as role, COUNT(u.id) as user_count
FROM role r
LEFT JOIN user_roles ur ON r.id = ur.role_id
LEFT JOIN users u ON ur.user_id = u.id
GROUP BY r.name
ORDER BY user_count DESC;

-- ============================================================================
-- 3. ORDER QUERIES
-- ============================================================================

-- Get all orders with user details
SELECT o.id, o.order_number, o.amount, o.status, o.order_date,
       u.first_name, u.last_name, u.email
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
ORDER BY o.order_date DESC;

-- Get pending orders
SELECT o.order_number, o.amount, o.order_date,
       u.first_name, u.last_name
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
WHERE o.status = 'PENDING'
ORDER BY o.order_date;

-- Get completed orders with order total
SELECT o.order_number, o.amount, o.order_date,
       u.first_name, u.last_name, c.name as company
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
LEFT JOIN company c ON u.company_id = c.id
WHERE o.status = 'COMPLETED'
ORDER BY o.order_date DESC;

-- Get orders by status (count and total amount)
SELECT status, COUNT(*) as order_count,
       SUM(amount) as total_amount,
       AVG(amount) as avg_amount
FROM orders
GROUP BY status
ORDER BY order_count DESC;

-- Get user with most orders
SELECT u.id, u.first_name, u.last_name, COUNT(o.id) as order_count,
       SUM(o.amount) as total_spent
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY order_count DESC
LIMIT 5;

-- Get orders placed in specific month (January 2024)
SELECT o.order_number, o.amount, o.status, o.order_date,
       u.first_name, u.last_name
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
WHERE MONTH(o.order_date) = 1 AND YEAR(o.order_date) = 2024
ORDER BY o.order_date;

-- Get top 5 orders by amount
SELECT o.order_number, o.amount, o.status, u.first_name, u.last_name
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
ORDER BY o.amount DESC
LIMIT 5;

-- ============================================================================
-- 4. COMPANY QUERIES
-- ============================================================================

-- Get all companies with employee count
SELECT id, name, industry, registration_number, website, employee_count
FROM company
ORDER BY employee_count DESC;

-- Get company with employee count and user count
SELECT c.id, c.name, c.industry, c.employee_count,
       COUNT(u.id) as assigned_users
FROM company c
LEFT JOIN users u ON c.id = u.company_id
GROUP BY c.id
ORDER BY assigned_users DESC;

-- Get employees per company
SELECT c.name as company, COUNT(u.id) as employee_count
FROM company c
LEFT JOIN users u ON c.id = u.company_id
GROUP BY c.id
ORDER BY employee_count DESC;

-- ============================================================================
-- 5. ADDRESS QUERIES
-- ============================================================================

-- Get all addresses with coordinates
SELECT id, street, city, state, zip_code, country, latitude, longitude
FROM address
ORDER BY city;

-- Get users by city
SELECT u.id, u.first_name, u.last_name, a.city, a.state
FROM users u
LEFT JOIN address a ON u.address_id = a.id
WHERE a.city = 'New York'
ORDER BY u.first_name;

-- Get all unique cities
SELECT DISTINCT city, state, country
FROM address
ORDER BY city;

-- ============================================================================
-- 6. PHONE NUMBER QUERIES
-- ============================================================================

-- Get users with their phone numbers
SELECT u.id, u.first_name, u.last_name, GROUP_CONCAT(upn.phone_number SEPARATOR ', ') as phone_numbers
FROM users u
LEFT JOIN user_phone_numbers upn ON u.id = upn.user_id
GROUP BY u.id
ORDER BY u.first_name;

-- Get phone number count per user
SELECT u.id, u.first_name, u.last_name, COUNT(upn.phone_number) as phone_count
FROM users u
LEFT JOIN user_phone_numbers upn ON u.id = upn.user_id
GROUP BY u.id
ORDER BY phone_count DESC;

-- ============================================================================
-- 7. DASHBOARD STATISTICS
-- ============================================================================

-- Dashboard Summary
SELECT
  (SELECT COUNT(*) FROM users) as total_users,
  (SELECT COUNT(*) FROM users WHERE active = true) as active_users,
  (SELECT COUNT(*) FROM orders) as total_orders,
  (SELECT SUM(amount) FROM orders) as total_revenue,
  (SELECT COUNT(DISTINCT company_id) FROM users) as companies,
  (SELECT AVG(amount) FROM orders) as avg_order_value;

-- Users and Orders Summary
SELECT
  u.id,
  u.first_name,
  u.last_name,
  c.name as company,
  u.active,
  COUNT(DISTINCT o.id) as order_count,
  COALESCE(SUM(o.amount), 0) as total_spent,
  COALESCE(MAX(o.order_date), 'No orders') as last_order
FROM users u
LEFT JOIN company c ON u.company_id = c.id
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY total_spent DESC;

-- ============================================================================
-- 8. DATA INTEGRITY CHECKS
-- ============================================================================

-- Check for users without addresses
SELECT id, first_name, last_name, email
FROM users
WHERE address_id IS NULL;

-- Check for users without company
SELECT id, first_name, last_name, email
FROM users
WHERE company_id IS NULL;

-- Check for orders without user
SELECT id, order_number, amount
FROM orders
WHERE user_id IS NULL;

-- Check for duplicate emails
SELECT email, COUNT(*) as count
FROM users
GROUP BY email
HAVING count > 1;

-- ============================================================================
-- 9. TRANSACTION ANALYSIS
-- ============================================================================

-- Monthly order summary
SELECT
  DATE_FORMAT(order_date, '%Y-%m') as month,
  COUNT(*) as order_count,
  SUM(amount) as monthly_revenue,
  AVG(amount) as avg_order_value
FROM orders
GROUP BY DATE_FORMAT(order_date, '%Y-%m')
ORDER BY month DESC;

-- User spending categories
SELECT
  u.id,
  u.first_name,
  u.last_name,
  CASE
    WHEN SUM(o.amount) > 3000 THEN 'VIP'
    WHEN SUM(o.amount) > 1500 THEN 'Premium'
    WHEN SUM(o.amount) > 0 THEN 'Active'
    ELSE 'No Orders'
  END as customer_tier,
  COALESCE(SUM(o.amount), 0) as total_spent
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY total_spent DESC;

-- ============================================================================
-- 10. EXPORT QUERIES (for reporting)
-- ============================================================================

-- Export user data
SELECT u.id, u.first_name, u.last_name, u.email, u.age, u.gender, u.active,
       c.name as company, a.street, a.city, a.state, a.zip_code
FROM users u
LEFT JOIN company c ON u.company_id = c.id
LEFT JOIN address a ON u.address_id = a.id
ORDER BY u.id;

-- Export orders data
SELECT o.order_number, o.amount, o.order_date, o.status,
       u.first_name, u.last_name, u.email
FROM orders o
LEFT JOIN users u ON o.user_id = u.id
ORDER BY o.order_date DESC;

