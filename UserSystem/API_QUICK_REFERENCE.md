# API Quick Reference Guide

## Quick Test Examples

### 1. Create a Company
```bash
curl -X POST http://localhost:8080/api/v1/companies \
  -H "Content-Type: application/json" \
  -d '{
    "name": "TechCorp",
    "industry": "Technology",
    "registrationNumber": "TC-12345",
    "website": "https://techcorp.com",
    "employeeCount": 500
  }'
```

### 2. Create a Role
```bash
curl -X POST http://localhost:8080/api/v1/roles \
  -H "Content-Type: application/json" \
  -d '{
    "name": "ADMIN",
    "description": "Administrator role with full access"
  }'
```

### 3. Create an Address
```bash
curl -X POST http://localhost:8080/api/v1/addresses \
  -H "Content-Type: application/json" \
  -d '{
    "street": "123 Main St",
    "city": "San Francisco",
    "state": "CA",
    "country": "USA",
    "zipCode": "94105",
    "latitude": 37.7749,
    "longitude": -122.4194
  }'
```

### 4. Create a User
```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123",
    "age": 30,
    "active": true,
    "gender": "MALE"
  }'
```

### 5. Get All Users (with Pagination)
```bash
# Page 0, 10 items per page
curl http://localhost:8080/api/v1/users?page=0&size=10&sort=id,desc
```

### 6. Search Users
```bash
curl http://localhost:8080/api/v1/users/search?search=john&page=0&size=10
```

### 7. Get User by Email
```bash
curl http://localhost:8080/api/v1/users/by-email?email=john@example.com
```

### 8. Get Active Users
```bash
curl http://localhost:8080/api/v1/users/active?active=true&page=0&size=10
```

### 9. Create an Order
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "orderNumber": "ORD-001",
    "amount": 1500.00,
    "orderDate": "2026-02-17T10:00:00",
    "status": "PENDING",
    "user": {
      "id": 1
    }
  }'
```

### 10. Get Orders by User
```bash
curl http://localhost:8080/api/v1/orders/user/1?page=0&size=10
```

### 11. Get Orders by Status
```bash
curl http://localhost:8080/api/v1/orders/status/PENDING?page=0&size=10
```

### 12. Get Orders by Date Range
```bash
curl "http://localhost:8080/api/v1/orders/date-range?startDate=2026-02-01T00:00:00&endDate=2026-02-28T23:59:59"
```

### 13. Update User
```bash
curl -X PUT http://localhost:8080/api/v1/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane@example.com",
    "age": 28,
    "active": true,
    "gender": "FEMALE"
  }'
```

### 14. Delete User
```bash
curl -X DELETE http://localhost:8080/api/v1/users/1
```

### 15. Get Companies by Industry
```bash
curl http://localhost:8080/api/v1/companies/industry/Technology
```

### 16. Get Addresses by City
```bash
curl http://localhost:8080/api/v1/addresses/city/San%20Francisco
```

### 17. Get Addresses by Country
```bash
curl http://localhost:8080/api/v1/addresses/country/USA
```

## Pagination Parameters

All list endpoints support pagination with these query parameters:

```
?page=0          # Page number (0-indexed)
&size=20         # Items per page
&sort=id,desc    # Sort field and direction
```

Example:
```bash
curl "http://localhost:8080/api/v1/users?page=0&size=15&sort=firstName,asc"
```

## HTTP Status Codes

| Code | Meaning |
|------|---------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 400 | Bad Request - Invalid input |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error |

## Response Structure

### Success Response (200/201)
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { /* entity data */ },
  "timestamp": "2026-02-17T20:00:00"
}
```

### Error Response (404/500)
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null,
  "timestamp": "2026-02-17T20:00:00"
}
```

## Common Filters

### By Status
```bash
curl http://localhost:8080/api/v1/orders/status/COMPLETED?page=0&size=20
```

### By Date Range
```bash
curl "http://localhost:8080/api/v1/orders/date-range?startDate=2026-01-01T00:00:00&endDate=2026-02-28T23:59:59"
```

### Search Across Multiple Fields
```bash
# Searches firstName, lastName, and email
curl "http://localhost:8080/api/v1/users/search?search=john&page=0&size=20"
```

## Entity Relationships

### User Relationships
- **One-to-One**: User ↔ Address
- **Many-to-One**: User → Company
- **One-to-Many**: User → Orders
- **Many-to-Many**: User ↔ Roles
- **Element Collection**: User → Phone Numbers

## Swagger UI

Access interactive API documentation at:
```
http://localhost:8080/swagger-ui.html
```

## Service Layer Details

### User Service
```
Methods:
- create(user)
- update(id, user)
- getById(id)
- getAll(page, size)
- delete(id)
- findByEmail(email)
- findByActive(active)
- findByActive(active, pageable)
- searchUsers(search, pageable)
- findByCompanyId(companyId)
```

### Order Service
```
Methods:
- create(order)
- update(id, order)
- getById(id)
- getAll(page, size)
- delete(id)
- findByUserId(userId)
- findByUserId(userId, pageable)
- findByStatus(status)
- findByStatus(status, pageable)
- findByDateRange(startDate, endDate)
- findByUserAndStatus(userId, status)
```

### Company Service
```
Methods:
- create(company)
- update(id, company)
- getById(id)
- getAll(page, size)
- delete(id)
- findByName(name)
- findByIndustry(industry)
```

### Role Service
```
Methods:
- create(role)
- update(id, role)
- getById(id)
- getAll(page, size)
- delete(id)
- findByName(name)
```

### Address Service
```
Methods:
- create(address)
- update(id, address)
- getById(id)
- getAll(page, size)
- delete(id)
- findByCity(city)
- findByCountry(country)
```

## Transaction Behavior

- **Write Operations** (POST, PUT, DELETE): Transactional with auto-rollback on error
- **Read Operations** (GET): Read-only transactions for optimization
- **Error Handling**: Automatic rollback on exceptions

## Logging

All service operations are logged:
```
[INFO] Creating user with email: john@example.com
[INFO] Updating user with id: 1
[DEBUG] Fetching user by id: 1
[DEBUG] Finding all users with pagination - page: 0, size: 20
[ERROR] User not found with id: 999
```

View logs in console or log files configured in application.properties

