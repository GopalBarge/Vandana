# Demo Project - Complete CRUD API with Modern Spring Boot Features

## Overview
This Spring Boot 4.0.2 project demonstrates a comprehensive CRUD application with complete service layers for multiple entities using the latest Spring Boot features and best practices.

## Project Structure

```
demo/
├── controller/
│   ├── UserController.java       # User management endpoints
│   ├── OrderController.java      # Order management endpoints
│   ├── RoleController.java       # Role management endpoints
│   ├── CompanyController.java    # Company management endpoints
│   └── AddressController.java    # Address management endpoints
├── service/
│   ├── CrudService.java          # Generic CRUD interface
│   ├── UserService.java          # User-specific service interface
│   ├── OrderService.java         # Order-specific service interface
│   ├── RoleService.java          # Role-specific service interface
│   ├── CompanyService.java       # Company-specific service interface
│   ├── AddressService.java       # Address-specific service interface
│   └── impl/
│       ├── UserServiceImpl.java   # User service implementation
│       ├── OrderServiceImpl.java  # Order service implementation
│       ├── RoleServiceImpl.java   # Role service implementation
│       ├── CompanyServiceImpl.java # Company service implementation
│       └── AddressServiceImpl.java # Address service implementation
├── repository/
│   ├── UserRepository.java       # User data access layer
│   ├── OrderRepository.java      # Order data access layer
│   ├── RoleRepository.java       # Role data access layer
│   ├── CompanyRepository.java    # Company data access layer
│   └── AddressRepository.java    # Address data access layer
├── entity/
│   ├── User.java                 # User entity with relationships
│   ├── Order.java                # Order entity
│   ├── Role.java                 # Role entity
│   ├── Company.java              # Company entity
│   └── Address.java              # Address entity
└── response/
    └── ApiResponse.java          # Standardized API response wrapper
```

## Modern Spring Boot Features Used

### 1. **Lombok Annotations**
- `@RequiredArgsConstructor` - Constructor injection for cleaner code
- `@Slf4j` - SLF4J logging without boilerplate
- `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@Builder` - Entity generation

### 2. **Spring Data JPA**
- `JpaRepository` - Built-in CRUD and query methods
- `Pageable` - Efficient pagination support
- `Page<T>` - Paginated results
- Custom `@Query` methods with JPQL

### 3. **Transaction Management**
- `@Transactional` - Declarative transaction management
- `readOnly = true` - Optimized read-only queries
- Automatic rollback on exceptions

### 4. **REST API Best Practices**
- `@RestController` - RESTful endpoint annotations
- `@RequestMapping` - Base URL mapping
- `@PathVariable` - URL parameter extraction
- `@RequestParam` - Query parameter handling
- Proper HTTP status codes (200, 201, 404, etc.)

### 5. **OpenAPI/Swagger Documentation**
- `@Tag` - Endpoint grouping in Swagger UI
- `@Operation` - Operation descriptions
- `@Parameter` - Parameter documentation
- Auto-generated API documentation at `/swagger-ui.html`

### 6. **Pagination & Sorting**
- `@PageableDefault` - Default pagination settings
- `Sort.Direction` - Configurable sort direction
- Support for multi-column sorting

### 7. **Generic Programming**
- Generic `CrudService<T>` interface
- Type-safe service implementations
- Reusable patterns across entities

### 8. **Error Handling**
- Centralized exception handling (via GlobalExceptionHandler)
- Meaningful error messages
- Standardized error responses

### 9. **Dependency Injection**
- Constructor-based injection (no field injection)
- Immutable dependencies
- Better testability

## API Endpoints

### Base URL: `/api/v1`

### User Endpoints
```
POST   /users                  - Create user
GET    /users                  - Get all users (paginated)
GET    /users/{id}             - Get user by ID
GET    /users/search?search=   - Search users
GET    /users/active?active=   - Get active users (paginated)
GET    /users/by-email?email=  - Get user by email
GET    /users/company/{id}     - Get users by company
PUT    /users/{id}             - Update user
DELETE /users/{id}             - Delete user
```

### Order Endpoints
```
POST   /orders                              - Create order
GET    /orders                              - Get all orders (paginated)
GET    /orders/{id}                         - Get order by ID
GET    /orders/user/{userId}                - Get orders by user (paginated)
GET    /orders/status/{status}              - Get orders by status (paginated)
GET    /orders/date-range?startDate=&endDate= - Get orders by date range
GET    /orders/user/{userId}/status/{status} - Get orders by user and status
PUT    /orders/{id}                         - Update order
DELETE /orders/{id}                         - Delete order
```

### Role Endpoints
```
POST   /roles                  - Create role
GET    /roles                  - Get all roles (paginated)
GET    /roles/{id}             - Get role by ID
GET    /roles/by-name?name=    - Get role by name
PUT    /roles/{id}             - Update role
DELETE /roles/{id}             - Delete role
```

### Company Endpoints
```
POST   /companies                 - Create company
GET    /companies                 - Get all companies (paginated)
GET    /companies/{id}            - Get company by ID
GET    /companies/by-name?name=   - Get company by name
GET    /companies/industry/{name} - Get companies by industry
PUT    /companies/{id}            - Update company
DELETE /companies/{id}            - Delete company
```

### Address Endpoints
```
POST   /addresses                 - Create address
GET    /addresses                 - Get all addresses (paginated)
GET    /addresses/{id}            - Get address by ID
GET    /addresses/city/{city}     - Get addresses by city
GET    /addresses/country/{country} - Get addresses by country
PUT    /addresses/{id}            - Update address
DELETE /addresses/{id}            - Delete address
```

## Service Layer Architecture

### CrudService Interface (Generic)
```java
public interface CrudService<T> {
    T create(T entity);
    T update(Long id, T entity);
    T getById(Long id);
    Page<T> getAll(int page, int size);
    void delete(Long id);
}
```

### Entity-Specific Services
Each entity has:
1. **Service Interface** - Extends CrudService with custom methods
2. **Service Implementation** - Uses `@Service`, `@Transactional`, and logging

### Features of Service Implementation
- **Constructor Injection** - Via `@RequiredArgsConstructor`
- **Logging** - All operations logged with `@Slf4j`
- **Transaction Management** - Read operations are `readOnly = true`
- **Error Handling** - Throws meaningful RuntimeExceptions
- **NULL Safety** - Uses Optional and .orElseThrow()

## Query Methods by Entity

### User Service
- `findByEmail(email)` - Find by email
- `findByActive(active)` - List active/inactive users
- `searchUsers(search, pageable)` - Full-text search
- `findByCompanyId(companyId)` - Find users in a company

### Order Service
- `findByUserId(userId)` - Find orders by user
- `findByStatus(status)` - Find orders by status
- `findByDateRange(start, end)` - Find orders in date range
- `findByUserAndStatus(userId, status)` - Find with combined filters

### Company Service
- `findByName(name)` - Find company by name
- `findByIndustry(industry)` - Find companies in industry

### Address Service
- `findByCity(city)` - Find addresses by city
- `findByCountry(country)` - Find addresses by country

### Role Service
- `findByName(name)` - Find role by name

## Response Format

### Success Response
```json
{
  "success": true,
  "message": "User created successfully",
  "data": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com"
  },
  "timestamp": "2026-02-17T20:00:00"
}
```

### Error Response
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null,
  "timestamp": "2026-02-17T20:00:00"
}
```

## Pagination Example

```
GET /api/v1/users?page=0&size=20&sort=id,desc

Response includes:
- content: array of items
- totalElements: total count
- totalPages: total page count
- currentPage: current page number
- size: items per page
```

## Key Technologies

- **Java 21** - Latest LTS Java version
- **Spring Boot 4.0.2** - Latest Spring Boot framework
- **Spring Data JPA** - Data access layer
- **Lombok** - Code generation and reduction
- **MySQL** - Database (configurable)
- **Swagger/OpenAPI** - API documentation
- **Maven** - Build tool

## Building and Running

```bash
# Clean build
mvn clean compile

# Package application
mvn package

# Run application
java -jar target/demo-0.0.1-SNAPSHOT.jar

# Access Swagger UI
http://localhost:8080/swagger-ui.html
```

## Database Schema

The application creates the following tables:
- `users` - User information
- `addresses` - Address information (One-to-One with User)
- `companies` - Company information
- `orders` - Order information
- `roles` - Role information
- `user_roles` - Many-to-Many mapping
- `user_phone_numbers` - ElementCollection for phone numbers

## Exception Handling

- **404 Not Found** - When entity not found
- **400 Bad Request** - Invalid input parameters
- **500 Internal Server Error** - Unexpected errors

See `GlobalExceptionHandler.java` for centralized error handling.

## Best Practices Implemented

✅ Layered architecture (Controller → Service → Repository)
✅ Generic interfaces for code reuse
✅ Constructor-based dependency injection
✅ Immutable dependencies via @RequiredArgsConstructor
✅ Declarative transaction management
✅ Read-only optimization for queries
✅ Comprehensive logging
✅ Pagination support for large datasets
✅ Custom query methods in repositories
✅ Standardized API response format
✅ OpenAPI/Swagger documentation
✅ Entity relationships (OneToOne, OneToMany, ManyToMany)
✅ Modern Java features (records, sealed classes ready)
✅ Clean code principles
✅ SOLID principles adherence

## Learning Points

This project demonstrates:
1. Complete CRUD operation implementation
2. Service layer abstraction and reusability
3. Spring Data JPA custom queries
4. Pagination and sorting
5. Transaction management
6. RESTful API design
7. API documentation with Swagger
8. Modern Spring Boot features
9. Lombok productivity features
10. Exception handling and logging

