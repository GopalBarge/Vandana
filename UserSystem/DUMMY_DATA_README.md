# Database Dummy Data - Complete Setup Guide

## 📋 Files Created

### 1. **dummy_data.sql**
   - **Location**: `src/main/resources/dummy_data.sql`
   - **Purpose**: Contains SQL INSERT statements for all tables
   - **Records**: ~73 total dummy records

### 2. **DATABASE_SETUP_GUIDE.md**
   - **Location**: `DATABASE_SETUP_GUIDE.md`
   - **Purpose**: Detailed setup instructions and data summary
   - **Contents**: How to import data, verification queries, testing with API

### 3. **COMMON_SQL_QUERIES.sql**
   - **Location**: `COMMON_SQL_QUERIES.sql`
   - **Purpose**: Pre-written SQL queries for common testing scenarios
   - **Contents**: 50+ useful queries for data analysis and verification

---

## 📊 Data Structure Overview

### Entity Relationships
```
┌─────────────────────────────────────────────────────────────┐
│                       ROLE (4 records)                       │
│                  ADMIN, USER, MANAGER, GUEST                 │
└──────────────────────────┬──────────────────────────────────┘
                           │
                    ┌──────▼──────┐
                    │ USER_ROLES  │
                    │  (15 pairs)  │
                    └──────┬──────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                    USERS (15 records)                        │
│           John Doe, Jane Smith, Michael Johnson...           │
└──┬──────────────────────────────────────────┬──────────────┬┘
   │                                          │              │
   │                                          │              │
┌──▼──────────┐                    ┌────────▼──────┐   ┌────▼──────────┐
│  ADDRESS    │                    │   COMPANY     │   │    ORDERS     │
│ (15 records)│                    │  (5 records)  │   │ (20 records)  │
│ NYC, SF,    │                    │ Tech, Finance │   │ ORD-001 to    │
│ Chicago...  │                    │ Consulting... │   │ ORD-020       │
└─────────────┘                    └───────────────┘   └───────────────┘

┌─────────────────────────────────────────────────────────────┐
│         USER_PHONE_NUMBERS (19 records)                      │
│              Phone numbers linked to users                   │
└─────────────────────────────────────────────────────────────┘
```

---

## 🎯 Quick Start

### Step 1: Import Data
```bash
# Using MySQL CLI
mysql -u root -p vandanadb < src/main/resources/dummy_data.sql
```

### Step 2: Verify Import
```sql
-- Check record counts
SELECT COUNT(*) FROM role;
SELECT COUNT(*) FROM company;
SELECT COUNT(*) FROM users;
SELECT COUNT(*) FROM orders;
```

### Step 3: Test Application
```bash
# Start the Spring Boot application
java -jar target/us-0.0.1-SNAPSHOT.jar

# Test API endpoints
curl http://localhost:8081/api/users
curl http://localhost:8081/api/companies
curl http://localhost:8081/api/orders
```

---

## 📈 Data Summary Table

| Entity | Count | Sample Records | Purpose |
|--------|-------|---|---------|
| **Role** | 4 | ADMIN, USER, MANAGER, GUEST | User permissions |
| **Company** | 5 | Tech Innovations, Global Solutions | User employers |
| **Address** | 15 | NY, SF, Chicago, Austin... | User locations |
| **Users** | 15 | John Doe, Jane Smith... | Main user profiles |
| **User-Roles** | 15 | Assigning roles to users | Access control |
| **Phone Numbers** | 19 | +1-555-XXXX format | User contact info |
| **Orders** | 20 | ORD-001 to ORD-020 | Purchase history |
| **TOTAL** | ~73 | — | Full test dataset |

---

## 🔍 Key Data Features

### 1. **Users (15 records)**
- Realistic names (John Doe, Jane Smith, etc.)
- Valid email format
- Age range: 26-50 years
- Both active and inactive users
- Distributed across 5 companies
- Associated with unique addresses
- Multiple phone numbers per user
- Various roles assigned

### 2. **Orders (20 records)**
- Order numbers: ORD-001 to ORD-020
- Amounts: $445.30 to $3,200.00
- Multiple order statuses: COMPLETED, PENDING, SHIPPED, CANCELLED
- Date range: January to March 2024
- Distributed across different users
- Some users have multiple orders

### 3. **Companies (5 records)**
- Different industries: Technology, Consulting, IT Services, Cloud Computing, Finance
- Registration numbers with unique formats
- Real website-like URLs
- Employee counts: 95-250

### 4. **Addresses (15 records)**
- Real US cities and coordinates
- All 50 states represented
- Proper latitude/longitude values
- ZIP codes in correct formats

### 5. **Roles & Assignments**
- 4 different roles with clear descriptions
- Users assigned to 1-2 roles
- Mix of all role types across users
- Proper admin, manager, and user distribution

---

## 🧪 Testing Scenarios

### Scenario 1: View All Users with Orders
```sql
SELECT u.first_name, u.last_name, COUNT(o.id) as order_count, 
       SUM(o.amount) as total_spent
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
ORDER BY total_spent DESC;
```

### Scenario 2: Find Top Customers
```sql
SELECT u.id, u.first_name, u.last_name,
       COUNT(o.id) as orders,
       SUM(o.amount) as spent
FROM users u
LEFT JOIN orders o ON u.id = o.user_id
GROUP BY u.id
HAVING COUNT(o.id) > 0
ORDER BY spent DESC LIMIT 5;
```

### Scenario 3: Admin Users List
```sql
SELECT DISTINCT u.id, u.first_name, u.last_name, u.email
FROM users u
JOIN user_roles ur ON u.id = ur.user_id
JOIN role r ON ur.role_id = r.id
WHERE r.name = 'ADMIN';
```

### Scenario 4: Monthly Revenue
```sql
SELECT DATE_FORMAT(order_date, '%Y-%m') as month,
       COUNT(*) as orders,
       SUM(amount) as revenue
FROM orders
GROUP BY month
ORDER BY month DESC;
```

---

## 📂 File Locations

```
UserSystem/
├── src/main/resources/
│   └── dummy_data.sql                 ← Main SQL insert script
├── DATABASE_SETUP_GUIDE.md            ← Setup instructions
├── COMMON_SQL_QUERIES.sql             ← Useful test queries
└── pom.xml                            ← Maven configuration
```

---

## ⚠️ Important Notes

### Referential Integrity
- Data is inserted in proper order to maintain foreign key constraints
- Parent tables (roles, companies, addresses) before child tables (users, orders)
- ElementCollections inserted after parent records

### Timestamps
- All user creation timestamps use `NOW()` function
- Order dates use fixed dates for consistent testing
- Dates are in YYYY-MM-DD HH:MM:SS format

### Sample Data
- All emails follow username@example.com format
- Passwords are shown as 'hashed_password_X' (for security demo)
- Phone numbers follow standard +1-555-XXXX format
- Coordinates are real US city coordinates

### Cleanup
If you need to reset the database:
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

---

## 🔗 Related Endpoints to Test

Once data is imported and app is running on port 8081:

### Users API
- `GET /api/users` - List all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/{id}/orders` - Get user's orders
- `GET /api/users/{id}/roles` - Get user's roles

### Companies API
- `GET /api/companies` - List all companies
- `GET /api/companies/{id}` - Get company details
- `GET /api/companies/{id}/users` - Get company employees

### Orders API
- `GET /api/orders` - List all orders
- `GET /api/orders/{id}` - Get order details
- `GET /api/orders?status=PENDING` - Filter by status

### Roles API
- `GET /api/roles` - List all roles

---

## 📞 Support Commands

### Check database size
```sql
SELECT 
  table_name,
  ROUND(((data_length + index_length) / 1024 / 1024), 2) AS size_mb
FROM information_schema.TABLES
WHERE table_schema = 'vandanadb'
ORDER BY size_mb DESC;
```

### Check current row counts
```sql
SELECT 
  COUNT(*) as total_users,
  SUM(CASE WHEN active = true THEN 1 ELSE 0 END) as active_users,
  SUM(CASE WHEN active = false THEN 1 ELSE 0 END) as inactive_users
FROM users;
```

### Backup data
```bash
mysqldump -u root -p vandanadb > vandanadb_backup.sql
```

### Restore from backup
```bash
mysql -u root -p vandanadb < vandanadb_backup.sql
```

---

## ✅ Verification Checklist

- [ ] dummy_data.sql file created successfully
- [ ] SQL script executed without errors
- [ ] All 4 roles inserted
- [ ] All 5 companies inserted
- [ ] All 15 addresses inserted
- [ ] All 15 users inserted
- [ ] All 15 user-role assignments created
- [ ] All 19 phone numbers linked
- [ ] All 20 orders created
- [ ] Spring Boot application runs without errors
- [ ] Swagger UI accessible at http://localhost:8081/swagger-ui.html
- [ ] API endpoints return dummy data

---

## 🎓 Learning Resources

This dummy data is ideal for:
- Testing CRUD operations
- Learning JPA relationships (OneToOne, OneToMany, ManyToMany)
- Testing Swagger/OpenAPI documentation
- Understanding database design
- Testing complex queries
- API integration testing
- Performance testing scenarios

---

**Last Updated**: February 17, 2026
**Database**: MySQL (vandanadb)
**Total Records**: ~73
**Status**: ✅ Ready to use

