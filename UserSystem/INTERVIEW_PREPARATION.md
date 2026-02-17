# 📚 Interview Preparation Guide - User System Project
## Important Annotations, Logic & Classes with One-Liner Explanations

---

## 🎯 Quick Reference Index

1. [Spring Annotations](#1-spring-annotations)
2. [JPA/Persistence Annotations](#2-jpapersistence-annotations)
3. [Lombok Annotations](#3-lombok-annotations)
4. [OpenAPI/Swagger Annotations](#4-openapiswagger-annotations)
5. [Entity Relationships](#5-entity-relationships)
6. [Key Classes & Their Purpose](#6-key-classes--their-purpose)
7. [Design Patterns Used](#7-design-patterns-used)
8. [Important Logics & Concepts](#8-important-logics--concepts)
9. [Interview Q&A](#9-interview-qa)

---

## 1. SPRING ANNOTATIONS

### @SpringBootApplication
**Explanation**: Marks the class as Spring Boot application entry point; combines @Configuration, @EnableAutoConfiguration, and @ComponentScan.

```java
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

### @RestController
**Explanation**: Combines @Controller + @ResponseBody; automatically serializes return objects to JSON/XML and marks class as REST endpoint handler.

```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController { }
```

### @Service
**Explanation**: Spring stereotype annotation marking a class as a business logic/service layer component; enables auto-detection and dependency injection.

```java
@Service
public class UserServiceImpl implements UserService { }
```

### @Repository
**Explanation**: Spring stereotype annotation for data access layer; marks interface as DAO and enables Spring Data JPA proxy generation.

```java
public interface UserRepository extends JpaRepository<User, Long> { }
```

### @Component
**Explanation**: Generic stereotype annotation for any Spring-managed component; parent class for @Service, @Repository, @Controller.

### @RequestMapping / @GetMapping / @PostMapping / @PutMapping / @DeleteMapping
**Explanation**: Map HTTP requests to controller methods; @GetMapping is shorthand for @RequestMapping(method = GET).

```java
@PostMapping          // POST /api/v1/users
@PutMapping("/{id}") // PUT /api/v1/users/{id}
@DeleteMapping("/{id}") // DELETE /api/v1/users/{id}
```

### @RequestBody
**Explanation**: Binds HTTP request body to a method parameter; automatically deserializes JSON/XML to Java object.

```java
public ResponseEntity<ApiResponse<User>> createUser(@RequestBody User user) { }
```

### @PathVariable
**Explanation**: Extracts value from URI path segment and binds it to method parameter.

```java
public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) { }
// Matches: /api/v1/users/123 → id = 123L
```

### @RequestParam
**Explanation**: Extracts query parameters from URL and binds to method parameter; optional by default.

```java
public List<User> searchUsers(@RequestParam String email, @RequestParam(required = false) Integer age) { }
// URL: /api/users?email=john@example.com&age=30
```

### @Transactional
**Explanation**: Marks method as transactional; auto-commits on success or rollback on exception; enables @Transactional(readOnly=true) for query optimization.

```java
@Transactional
public User create(User user) { return userRepository.save(user); }

@Transactional(readOnly = true)
public User getById(Long id) { return userRepository.findById(id).orElse(null); }
```

### @RequiredArgsConstructor
**Explanation**: Lombok annotation generating constructor with final fields as parameters; enables constructor-based dependency injection.

```java
@RequiredArgsConstructor
public class UserServiceImpl {
    private final UserRepository userRepository; // Constructor param
}
// Generated: public UserServiceImpl(UserRepository userRepository) { this.userRepository = userRepository; }
```

### @Slf4j
**Explanation**: Lombok annotation auto-generating logger instance; equivalent to Logger log = LoggerFactory.getLogger(ClassName.class);

```java
@Slf4j
public class UserServiceImpl {
    // Use: log.info("Creating user");
}
```

### @PageableDefault
**Explanation**: Sets default pagination parameters (size, page, sort) when @Pageable is not explicitly provided in request.

```java
@GetMapping
public Page<User> getAllUsers(
    @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
    Pageable pageable) { }
```

---

## 2. JPA/PERSISTENCE ANNOTATIONS

### @Entity
**Explanation**: Marks class as JPA entity; maps to database table; required for ORM mapping.

```java
@Entity
@Table(name = "users")
public class User { }
```

### @Table
**Explanation**: Customizes table name, schema, and adds constraints like unique indexes; if omitted, uses entity class name.

```java
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class User { }
```

### @Id
**Explanation**: Marks field as primary key; required for every entity.

```java
@Id
private Long id;
```

### @GeneratedValue
**Explanation**: Specifies primary key generation strategy; IDENTITY (auto-increment), SEQUENCE, TABLE, UUID.

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

### @Column
**Explanation**: Customizes column properties: name, nullable, unique, length, precision for numbers.

```java
@Column(nullable = false, unique = true, length = 100)
private String email;
```

### @Enumerated
**Explanation**: Specifies how enum is stored: STRING (enum name) or ORDINAL (enum index); STRING preferred for readability.

```java
@Enumerated(EnumType.STRING)
private Gender gender; // Stores 'MALE' or 'FEMALE' instead of 0,1
```

### @OneToOne
**Explanation**: One-to-one relationship; one User has exactly one Address; cascade specifies if child is deleted when parent is deleted.

```java
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "address_id")
private Address address;
```

### @OneToMany
**Explanation**: One-to-many relationship; one User has multiple Orders; mappedBy indicates reverse side; orphanRemoval deletes orphaned children.

```java
@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Order> orders = new ArrayList<>();
```

### @ManyToOne
**Explanation**: Many-to-one relationship; multiple Users belong to one Company; FetchType.LAZY loads company on demand (default is EAGER).

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "company_id")
private Company company;
```

### @ManyToMany
**Explanation**: Many-to-many relationship; multiple Users can have multiple Roles; requires junction table; one side is owning side, other is inverse side.

```java
@ManyToMany
@JoinTable(
    name = "user_roles",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id")
)
private Set<Role> roles = new HashSet<>();
```

### @JoinColumn
**Explanation**: Specifies foreign key column name in database; optional but improves clarity.

```java
@JoinColumn(name = "company_id")
private Company company;
```

### @JoinTable
**Explanation**: Configures junction table for @ManyToMany; specifies table name, join columns, and inverse join columns.

```java
@JoinTable(
    name = "user_roles",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id")
)
```

### @ElementCollection
**Explanation**: Marks collection of simple types (String, Integer, Enum); stored in separate table; ideal for phone numbers, tags, etc.

```java
@ElementCollection
@CollectionTable(name = "user_phone_numbers", joinColumns = @JoinColumn(name = "user_id"))
@Column(name = "phone_number")
private Set<String> phoneNumbers = new HashSet<>();
```

### @CollectionTable
**Explanation**: Configures table for @ElementCollection; specifies table name and join columns.

```java
@CollectionTable(name = "user_phone_numbers", joinColumns = @JoinColumn(name = "user_id"))
```

### @Transient
**Explanation**: Excludes field from persistence; not mapped to database column; useful for calculated/temporary fields.

```java
@Transient
private String temporaryField; // Not stored in DB
```

---

## 3. LOMBOK ANNOTATIONS

### @Getter / @Setter
**Explanation**: Auto-generates getter/setter methods for all fields; reduces boilerplate code.

```java
@Getter
@Setter
public class User {
    private String email; // Generates getEmail() and setEmail()
}
```

### @NoArgsConstructor
**Explanation**: Generates constructor with no parameters; required by JPA for reflection.

```java
@NoArgsConstructor
public class User { }
// Generated: public User() { }
```

### @AllArgsConstructor
**Explanation**: Generates constructor with all fields as parameters; useful for testing and object creation.

```java
@AllArgsConstructor
public class User { }
// Generated: public User(Long id, String email, ...) { }
```

### @Builder
**Explanation**: Generates builder pattern; enables fluent object creation like User.builder().email("test").build(); reduces constructor chaos.

```java
@Builder
public class User { }
// Usage: User.builder().email("test@example.com").age(30).build();
```

### @ToString / @EqualsAndHashCode
**Explanation**: Generates toString(), equals(), and hashCode(); can exclude fields with @Exclude if needed.

```java
@ToString
@EqualsAndHashCode
public class User { }
```

### @Data
**Explanation**: Combines @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor; all-in-one annotation.

```java
@Data
public class User { } // Generates all above methods
```

---

## 4. OPENAPI/SWAGGER ANNOTATIONS

### @Tag
**Explanation**: Groups endpoints in Swagger UI under a tag/category; improves API documentation organization.

```java
@RestController
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController { }
```

### @Operation
**Explanation**: Documents endpoint operation in Swagger UI; provides summary and description.

```java
@GetMapping("/{id}")
@Operation(summary = "Get user by ID", description = "Fetch a specific user by their ID")
public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) { }
```

### @Schema
**Explanation**: Customizes field/parameter documentation in Swagger; adds description, examples, validation info.

```java
@Schema(description = "User email address", example = "john@example.com")
private String email;
```

### @ApiResponse
**Explanation**: Documents HTTP response code and format; improves API clarity.

```java
@ApiResponse(responseCode = "200", description = "User found successfully")
@ApiResponse(responseCode = "404", description = "User not found")
```

---

## 5. ENTITY RELATIONSHIPS

### OneToOne: User ↔ Address
**Explanation**: One user has exactly one address; when user is deleted, address is also deleted (cascade); simplest relationship.

```
User (id=1) ──► Address (id=1)
         1:1 relationship
```

### ManyToOne: User ↔ Company
**Explanation**: Multiple users can work in same company; delete user doesn't delete company; load company lazily for performance.

```
Company (id=1) ◄── User (id=1)
   ↑              User (id=2)
   └─ Many-to-one └──  User (id=3)
```

### OneToMany: User ↔ Orders
**Explanation**: One user can have multiple orders; inverse of ManyToOne; delete user cascades to orders; orphanRemoval cleans up old orders.

```
User (id=1) ──┬──► Order (id=1)
              ├──► Order (id=2)
              └──► Order (id=3)
            1:Many relationship
```

### ManyToMany: User ↔ Roles
**Explanation**: Users can have multiple roles and roles can have multiple users; requires junction table (user_roles); bidirectional mapping.

```
        ┌─────────────┐
        │ user_roles  │
User ───┤ (junction)  ├─── Role
    Many│             │Many
        └─────────────┘
```

### ElementCollection: User �� PhoneNumbers
**Explanation**: Simple collection of values (not entities); stored in separate table; no separate entity needed for phone numbers.

```
User (id=1) ──┬──► "+1-555-0101"
              └──► "+1-555-0102"
            ElementCollection
```

---

## 6. KEY CLASSES & THEIR PURPOSE

### Entity Classes

#### User.java
**Purpose**: Core domain entity representing a user with profile info, relationships to company/address/roles/orders/phone numbers.

**Key Fields**:
- `id` - Primary key (auto-increment)
- `email` - Unique identifier
- `address` - OneToOne (cascade delete)
- `company` - ManyToOne (lazy load)
- `orders` - OneToMany (cascade delete, orphan removal)
- `roles` - ManyToMany (via user_roles junction table)
- `phoneNumbers` - ElementCollection (simple string collection)

#### Address.java
**Purpose**: Represents physical address with coordinates; linked to User via OneToOne; immutable data class.

#### Company.java
**Purpose**: Represents employer/organization; multiple users can belong to same company; inverse OneToMany to User.

#### Role.java
**Purpose**: Authorization/permission entity; multiple users can have multiple roles (ADMIN, USER, MANAGER, GUEST).

#### Order.java
**Purpose**: Transaction/purchase history; one order belongs to one user; immutable order data for audit trail.

### Service Layer

#### CrudService<T, ID> (Interface)
**Purpose**: Generic base interface defining standard CRUD operations; reduces code duplication across all services.

**Methods**:
- `create(T)` - Insert new entity
- `getById(ID)` - Fetch by primary key
- `getAll(int page, int size)` - Paginated fetch
- `update(ID, T)` - Update existing entity
- `delete(ID)` - Delete by primary key
- `deleteAll()` - Delete all (careful!)

#### UserServiceImpl
**Purpose**: Business logic for user operations; validates, transforms, logs user CRUD operations.

**Key Methods**:
- `create()` - Validate email uniqueness before saving
- `update()` - Update only provided fields
- `getById()` - Lazy load company/roles/orders as needed
- `getAll()` - Return paginated results

#### Other ServiceImpl Classes
**Purpose**: Similar pattern for Address, Company, Role, Order; each handles domain-specific business logic.

### Controller Layer

#### UserController
**Purpose**: REST endpoint handler for all user operations; defines request/response mapping; documentation via @Operation.

**Endpoints**:
- `POST /api/v1/users` - Create user
- `GET /api/v1/users/{id}` - Get user
- `GET /api/v1/users` - List all (paginated)
- `PUT /api/v1/users/{id}` - Update user
- `DELETE /api/v1/users/{id}` - Delete user

#### Other Controllers
**Purpose**: Similar REST endpoints for Address, Company, Role, Order management.

### Exception Handling

#### GlobalExceptionHandler
**Purpose**: Centralized exception handling for entire application; catches exceptions and returns consistent error responses.

**Key Methods**:
- `handleNotFound()` - Returns 404 for ResourceNotFoundException
- `handleGeneral()` - Returns 500 for unexpected exceptions

**Benefit**: No try-catch blocks scattered across controllers; single point of exception translation.

#### ResourceNotFoundException
**Purpose**: Custom exception thrown when entity not found; extends RuntimeException for automatic transaction rollback.

### Response Classes

#### ApiResponse<T>
**Purpose**: Unified API response wrapper; ensures consistent response format for success/failure cases.

**Format**:
```json
{
  "success": true,
  "message": "User created successfully",
  "data": { ... },
  "timestamp": "2024-02-17T10:30:00"
}
```

#### ErrorResponse
**Purpose**: Error-specific response format; contains error code, details, timestamp for debugging.

---

## 7. DESIGN PATTERNS USED

### Repository Pattern
**Explanation**: Abstracts data access logic; UserRepository extends JpaRepository; enables easy switching between databases.

```java
public interface UserRepository extends JpaRepository<User, Long> { }
```

### Service Layer Pattern
**Explanation**: Separates business logic from controllers; CrudService defines standard operations; implementations add specific logic.

```java
public interface CrudService<T, ID> {
    T create(T entity);
    T getById(ID id);
    // ...
}
```

### Dependency Injection (Constructor-based)
**Explanation**: Dependencies injected via constructor; prevents tight coupling; @RequiredArgsConstructor auto-generates constructor.

```java
@Service
@RequiredArgsConstructor
public class UserServiceImpl {
    private final UserRepository userRepository; // Injected automatically
}
```

### Builder Pattern
**Explanation**: Fluent object creation avoiding telescoping constructors; @Builder annotation generates builder.

```java
User user = User.builder()
    .firstName("John")
    .email("john@example.com")
    .age(30)
    .build();
```

### Pagination Pattern
**Explanation**: Returns results in chunks; @PageableDefault sets defaults; reduces memory usage for large datasets.

```java
Page<User> users = userService.getAll(0, 20); // Page 0, size 20
```

### Global Exception Handler Pattern
**Explanation**: Centralized exception handling; consistent error responses; reduces try-catch duplication.

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(...) { }
}
```

---

## 8. IMPORTANT LOGICS & CONCEPTS

### Cascade Types
**Explanation**: Controls how changes to parent entity affect child entities.

| Cascade Type | Behavior |
|---|---|
| `ALL` | All operations cascade (save, update, delete) |
| `PERSIST` | Only save cascades |
| `MERGE` | Only update cascades |
| `REMOVE` | Only delete cascades |
| `DETACH` | Only detach cascades |
| `REFRESH` | Only refresh cascades |

**Example**:
```java
@OneToOne(cascade = CascadeType.ALL) // Delete user → delete address
private Address address;

@OneToMany(cascade = CascadeType.ALL) // Delete user → delete all orders
private List<Order> orders;
```

### Fetch Types
**Explanation**: Controls when related data is loaded from database.

| Fetch Type | Behavior | Performance |
|---|---|---|
| `LAZY` | Load when accessed (default for @ManyToOne) | Good (avoids N+1) |
| `EAGER` | Load immediately with parent (default for @OneToOne) | Slower (loads unnecessary data) |

**Example**:
```java
@ManyToOne(fetch = FetchType.LAZY) // Load company only when accessed
private Company company;

@OneToOne(fetch = FetchType.EAGER) // Always load address with user
private Address address;
```

### N+1 Query Problem
**Explanation**: Loading parent and then accessing child property causes N queries (1 parent + N children); solved with join fetch or entity graph.

```java
// ❌ Bad: Causes N+1 problem
List<User> users = userRepository.findAll(); // 1 query
users.forEach(u -> u.getCompany()); // N queries (1 per user)

// ✅ Good: Use lazy loading intentionally or fetch join
@Query("SELECT u FROM User u JOIN FETCH u.company")
List<User> findAllWithCompany();
```

### Orphan Removal
**Explanation**: Automatically deletes child entity when removed from parent collection; useful for cascading deletes.

```java
@OneToMany(orphanRemoval = true)
private List<Order> orders; // Delete from orders list → delete order from DB
```

### Transactional Boundaries
**Explanation**: @Transactional marks method as database transaction; auto-commit on success, rollback on exception.

```java
@Transactional
public User create(User user) {
    userRepository.save(user); // Transaction active
    // Exception here → automatic rollback
    return user;
}

@Transactional(readOnly = true)
public User getById(Long id) {
    // Optimized: doesn't track changes, no flush
    return userRepository.findById(id).orElse(null);
}
```

### LazyInitializationException
**Explanation**: Accessing uninitialized lazy-loaded property outside transaction; common when session closes.

```java
// ❌ Problem: Accessing lazy property outside @Transactional
User user = userRepository.findById(1L).get();
user.getCompany(); // LazyInitializationException: could not initialize proxy

// ✅ Solution 1: Load inside @Transactional method
@Transactional
public User getUserWithCompany(Long id) {
    User user = userRepository.findById(id).get();
    user.getCompany(); // OK: still in transaction
    return user;
}

// ✅ Solution 2: Use join fetch
@Query("SELECT u FROM User u JOIN FETCH u.company WHERE u.id = ?1")
User findByIdWithCompany(Long id);

// ✅ Solution 3: Eager load if needed often
@ManyToOne(fetch = FetchType.EAGER)
private Company company;
```

### Page vs List
**Explanation**: Page contains metadata (total elements, pages, current page); better for pagination UI.

```java
Page<User> page = userRepository.findAll(PageRequest.of(0, 20));
page.getTotalElements(); // Total count
page.getTotalPages(); // Number of pages
page.getContent(); // Actual data (List<User>)
page.getNumber(); // Current page
page.getSize(); // Page size
```

---

## 9. INTERVIEW Q&A

### Q1: Explain the difference between @OneToOne, @OneToMany, @ManyToOne, and @ManyToMany?
**A**: 
- **@OneToOne**: One-to-one mapping (User ↔ Address); cascade and orphanRemoval common
- **@OneToMany**: One entity to multiple children (User → Orders); inverse side of @ManyToOne
- **@ManyToOne**: Multiple to one (many Users → one Company); owning side; use FetchType.LAZY
- **@ManyToMany**: Multiple to multiple (Users ↔ Roles); requires junction table; one side is owning side

### Q2: What is the difference between FetchType.LAZY and FetchType.EAGER?
**A**: 
- **LAZY**: Loads related data only when accessed; better performance; prevents unnecessary queries; default for @ManyToOne
- **EAGER**: Loads related data immediately with parent; slower but ensures data is available; default for @OneToOne; can cause N+1 problem

### Q3: What is the N+1 query problem and how to solve it?
**A**: 
- **Problem**: Loading parent (1 query) then accessing child property in loop (N queries per entity)
- **Solution 1**: Use join fetch in JPQL: `SELECT u FROM User u JOIN FETCH u.company`
- **Solution 2**: Use @EntityGraph for declarative eager loading
- **Solution 3**: Load child data separately and map manually

### Q4: What is cascade and orphanRemoval, and when to use them?
**A**: 
- **cascade**: When parent operation (save/update/delete) cascades to children; use CascadeType.ALL for owned entities
- **orphanRemoval**: Automatically delete child when removed from parent collection; alternative to cascade delete
- **Use together**: `@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)` for strong ownership

### Q5: Explain @Transactional and why it's important?
**A**: 
- Marks method as transactional; all database operations within method form single transaction
- On success: auto-commit; on exception: auto-rollback
- Use `readOnly = true` for query methods to optimize (no change tracking)
- Prevents partial updates (all-or-nothing principle)

### Q6: What's the difference between a Service and a Repository?
**A**: 
- **Repository**: Data access layer; handles database queries; @Repository annotation; Spring generates proxy for JpaRepository
- **Service**: Business logic layer; calls repository; validates data; performs transformations; @Service annotation

### Q7: Why use dependency injection instead of `new` keyword?
**A**: 
- Loose coupling: Easy to swap implementations
- Testing: Mock dependencies for unit tests
- Lifecycle management: Spring manages object creation/destruction
- Configuration: Externalize component relationships

### Q8: What is the builder pattern and why use @Builder?
**A**: 
- **Builder Pattern**: Fluent API for object construction avoiding telescoping constructors
- **@Builder**: Lombok generates builder code reducing boilerplate
- **Example**: `User.builder().email("test").age(30).build()`

### Q9: What's the purpose of GlobalExceptionHandler?
**A**: 
- Centralized exception handling for entire application
- Catches exceptions and returns consistent error responses
- Avoids try-catch blocks scattered across controllers
- Enables single point of error translation and logging

### Q10: Explain the difference between @RequestBody and @RequestParam?
**A**: 
- **@RequestBody**: Extracts HTTP body (JSON/XML) and deserializes to Java object
- **@RequestParam**: Extracts query string parameter (?key=value) and binds to method parameter
- **Use @RequestBody**: For complex objects; **Use @RequestParam**: For simple values/filtering

### Q11: What is @ElementCollection and when to use it?
**A**: 
- Maps collection of simple types (String, Integer, Enum) without creating separate entity
- Stored in separate table with foreign key back to parent
- **Use for**: Phone numbers, tags, email addresses, simple collections
- **Don't use for**: Complex objects (create entity instead)

### Q12: Explain lazy initialization exception and how to prevent it?
**A**: 
- **Cause**: Accessing lazy-loaded property outside @Transactional context; session closed
- **Prevention 1**: Access property inside @Transactional method
- **Prevention 2**: Use join fetch: `SELECT u FROM User u JOIN FETCH u.company`
- **Prevention 3**: Set FetchType.EAGER if always needed (performance trade-off)

---

## 📋 QUICK CHEAT SHEET

```java
// Entity Declaration
@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    
    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Column Constraints
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    // Enum Field
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
    // One-to-One (Owning Side)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;
    
    // Many-to-One (Owning Side)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    
    // One-to-Many (Inverse Side)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();
    
    // Many-to-Many (Owning Side)
    @ManyToMany
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
    
    // Simple Collection (ElementCollection)
    @ElementCollection
    @CollectionTable(name = "user_phone_numbers", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "phone_number")
    private Set<String> phoneNumbers = new HashSet<>();
}

// Service Layer
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    
    public User create(User user) {
        log.info("Creating user: {}", user.getEmail());
        return userRepository.save(user);
    }
    
    @Transactional(readOnly = true)
    public User getById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}

// Controller Layer
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "User Management")
public class UserController {
    private final UserService userService;
    
    @PostMapping
    @Operation(summary = "Create user")
    public ResponseEntity<ApiResponse<User>> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("User created", userService.create(user)));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(
            ApiResponse.success("User fetched", userService.getById(id))
        );
    }
    
    @GetMapping
    @Operation(summary = "List all users")
    public ResponseEntity<ApiResponse<Page<User>>> getAllUsers(
        @PageableDefault(size = 20, page = 0, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(
            ApiResponse.success("Users fetched", 
                userService.getAll(pageable.getPageNumber(), pageable.getPageSize()))
        );
    }
}

// Exception Handling
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse.builder()
                .success(false)
                .error("NOT_FOUND")
                .details(ex.getMessage())
                .build());
    }
}
```

---

## 🎓 Key Takeaways for Interviews

1. **JPA Relationships**: Know differences between OneToOne, OneToMany, ManyToOne, ManyToMany
2. **Fetch Strategy**: LAZY for ManyToOne, EAGER for OneToOne; understand N+1 problem
3. **Cascade & Orphan Removal**: Use for owned entities; prevents orphaned records
4. **Transactional Boundaries**: Auto-commit/rollback; readOnly = true for queries
5. **Dependency Injection**: Constructor-based preferred; enables testing and loose coupling
6. **Design Patterns**: Repository, Service, DAO, Builder patterns used throughout
7. **Exception Handling**: GlobalExceptionHandler for centralized error handling
8. **Annotations**: Know purpose of @Entity, @Column, @Table, @Transactional, @Service, @Controller
9. **REST Best Practices**: Use proper HTTP methods, consistent response format, pagination
10. **Lazy Initialization**: Understand and prevent LazyInitializationException

---

**Last Updated**: February 17, 2026  
**Total Annotations Covered**: 50+  
**Total Classes Explained**: 15+  
**Ready for Interview**: ✅

