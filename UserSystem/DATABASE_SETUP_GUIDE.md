# Database Setup Guide - Dummy Data

## Overview
This guide explains how to set up the database with dummy data for the User System application.

## File Location
The SQL script is located at:
```
src/main/resources/dummy_data.sql
```

## Database: vandanadb

## How to Use

### Option 1: Using MySQL Command Line
```bash
# Connect to MySQL
mysql -u root -p

# Select the database
USE vandanadb;

# Run the SQL script
source /path/to/dummy_data.sql;
```

### Option 2: Using MySQL Workbench
1. Open MySQL Workbench
2. Connect to your MySQL server
3. Open the `dummy_data.sql` file
4. Execute the script (Ctrl + Shift + Enter or click the Execute button)

### Option 3: Using Command Line with Direct Execution
```bash
mysql -u root -p vandanadb < /path/to/dummy_data.sql
```

## Data Summary

### Tables and Record Count

| Table | Records | Description |
|-------|---------|-------------|
| role | 4 | Admin, User, Manager, Guest |
| company | 5 | Tech companies and services |
| address | 15 | US addresses with coordinates |
| users | 15 | User profiles with company and address references |
| user_roles | 15 | Many-to-many relationships (users assigned to roles) |
| user_phone_numbers | 19 | Phone numbers for users |
| orders | 20 | Orders placed by users |

### Total Records: ~73

## Entity Relationships

```
Role (4 records)
  ├── User-Roles → Users (15 records)
  └── Users → Addresses (15 records)
      └── Company (5 records)
      └── Orders (20 records)
      └── Phone Numbers (19 records)
```

## Sample Data Details

### Roles (4 records)
- **ADMIN** - Full system access
- **USER** - Basic user access
- **MANAGER** - Limited administrative access
- **GUEST** - Read-only access

### Companies (5 records)
1. Tech Innovations Inc - Technology
2. Global Solutions Ltd - Consulting
3. Data Systems Corp - IT Services
4. Cloud Enterprises - Cloud Computing
5. Finance Plus Group - Financial Services

### Users (15 records)
Each user has:
- Basic profile (name, email, age, gender)
- Active/Inactive status
- Assigned company
- Assigned address
- One or more roles
- One or more phone numbers
- Multiple orders

### Sample User
```
ID: 1
Name: John Doe
Email: john.doe@example.com
Age: 32
Gender: MALE
Active: true
Company: Tech Innovations Inc
Address: 123 Main Street, New York, NY, USA
Phone: +1-555-0101, +1-555-0102
Roles: ADMIN
Orders: 2 (ORD-001, ORD-017)
```

### Orders (20 records)
- Order numbers: ORD-001 to ORD-020
- Amounts range from $445.30 to $3,200.00
- Statuses: COMPLETED, PENDING, SHIPPED, CANCELLED
- Dates: Jan 2024 to Mar 2024

## Verification

After importing the data, verify with these queries:

```sql
-- Count records in each table
SELECT COUNT(*) as role_count FROM role;
SELECT COUNT(*) as company_count FROM company;
SELECT COUNT(*) as address_count FROM address;
SELECT COUNT(*) as user_count FROM users;
SELECT COUNT(*) as order_count FROM orders;

-- View all users with details
SELECT u.id, u.first_name, u.last_name, u.email, c.name as company, 
       COUNT(o.id) as order_count
FROM users u
LEFT JOIN company c ON u.company_id = c.id
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY u.id;

-- View user roles
SELECT u.first_name, u.last_name, GROUP_CONCAT(r.name) as roles
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN role r ON ur.role_id = r.id
GROUP BY u.id;

-- View orders summary
SELECT u.first_name, u.last_name, COUNT(o.id) as total_orders, 
       SUM(o.amount) as total_spent
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY total_spent DESC;
```

## Testing with API

Once the data is imported and the Spring Boot application is running, you can test the APIs:

```bash
# Get all users
curl http://localhost:8081/api/users

# Get all companies
curl http://localhost:8081/api/companies

# Get all orders
curl http://localhost:8081/api/orders

# Get user by ID
curl http://localhost:8081/api/users/1

# Get user orders
curl http://localhost:8081/api/users/1/orders
```

## Notes

- All timestamps use `NOW()` which inserts the current date and time
- Passwords are shown as hashed for demo purposes (in real applications, use bcrypt)
- Latitude and longitude are real US coordinates for testing geolocation features
- Phone numbers follow standard US format (+1-555-XXXX)
- Order dates range from January to March 2024
- Some users are marked as inactive (user_id 13 - Richard Jackson)

## Cleanup

To remove all dummy data and reset the tables:

```sql
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE user_phone_numbers;
TRUNCATE TABLE orders;
TRUNCATE TABLE user_roles;
TRUNCATE TABLE users;
TRUNCATE TABLE address;
TRUNCATE TABLE company;
TRUNCATE TABLE role;
SET FOREIGN_KEY_CHECKS = 1;
```

## Additional Notes

- The script maintains referential integrity by inserting data in the correct order
- Foreign key relationships are properly maintained
- ElementCollection (phone numbers) are inserted after users are created
- ManyToMany relationships (user_roles) are established after both tables are populated

