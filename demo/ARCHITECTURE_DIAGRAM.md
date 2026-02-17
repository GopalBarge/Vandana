# Architecture Diagram

## Overall Application Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                      CLIENT (REST API Calls)                    │
│                    (cURL, Postman, Browser)                     │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                    CONTROLLER LAYER                             │
│  ┌──────────────┬─────────────┬──────────┬──────────┬────────┐  │
│  │UserController│OrderController│RoleController│CompanyController│AddressController│
│  └──────────────┴─────────────┴──────────┴──────────┴────────┘  │
│                                                                  │
│  Responsibilities:                                              │
│  • Handle HTTP requests                                         │
│  • Parse request parameters                                    │
│  • Return standardized ApiResponse<T>                          │
│  • Apply pagination/sorting                                    │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                    SERVICE LAYER                                │
│  ┌──────────────┬──────────────┬──────────┬──────────┬────────┐ │
│  │ UserService  │ OrderService │RoleService│CompanyService│AddressService│
│  └──────────────┴──────────────┴──────────┴──────────┴────────┘ │
│                                                                  │
│  ├─ All extend CrudService<T> (Generic Interface)              │
│  ├─ Implementation with @Service annotation                    │
│  ├─ @Transactional for transaction management                  │
│  ├─ @Slf4j for logging                                         │
│  ├─ Business logic implementation                              │
│  └─ Error handling and validation                              │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                  REPOSITORY LAYER                               │
│  ┌──────────────┬─────────────┬──────────┬──────────┬────────┐  │
│  │UserRepository│OrderRepository│RoleRepository│CompanyRepository│AddressRepository│
│  └──────────────┴─────────────┴──────────┴──────────┴────────┘  │
│                                                                  │
│  ├─ All extend JpaRepository<T, Long>                          │
│  ├─ Custom @Query methods for complex queries                  │
│  ├─ Finder methods (findByX, findByXAndY)                      │
│  ├─ Pagination support (Page<T>)                               │
│  └─ Automatic CRUD implementation                              │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                   DATABASE LAYER                                │
│                   (MySQL Database)                              │
│                                                                  │
│  ┌──────────┐  ┌─────────┐  ┌──────┐  ┌─────────┐ ┌────────┐   │
│  │users     │  │orders   │  │roles │  │companies│ │addresses│  │
│  └──────────┘  └─────────┘  └──────┘  └─────────┘ └────────┘   │
│                                                                  │
│  Relationships:                                                  │
│  • user_roles (Many-to-Many)                                   │
│  • user_phone_numbers (ElementCollection)                      │
│  • Foreign keys for One-to-Many/Many-to-One                    │
└─────────────────────────────────────────────────────────────────┘
```

## Data Flow Diagram

```
REQUEST:  GET /api/v1/users?page=0&size=10
    │
    ▼
┌─────────────────────────────┐
│ UserController              │
│ getAllUsers(Pageable)       │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│ UserService (Interface)     │
│ getAll(int page, int size)  │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│ UserServiceImpl              │
│ @Transactional(readOnly)    │
│ PageRequest.of(0, 10)       │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│ UserRepository              │
│ findAll(Pageable)           │
│ (JpaRepository method)      │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│ MySQL Database              │
│ SELECT * FROM users LIMIT 0,10
└──────────────┬──────────────┘
               │
               ▼
         Page<User>
               │
               ▼
┌─────────────────────────────┐
│ UserServiceImpl              │
│ Return Page<User>           │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│ UserController              │
│ Wrap in ApiResponse<T>      │
│ Set HTTP 200 status         │
└──────────────┬──────────────┘
               │
               ▼
           JSON Response:
{
  "success": true,
  "message": "Users fetched successfully",
  "data": [Page of users],
  "timestamp": "2026-02-17T20:00:00"
}
```

## Service Layer Architecture

```
┌────────────────────────────────────────────────────────┐
│         CrudService<T> (Generic Interface)             │
│                                                         │
│  + create(T entity): T                                 │
│  + update(Long id, T entity): T                        │
│  + getById(Long id): T                                 │
│  + getAll(int page, int size): Page<T>                │
│  + delete(Long id): void                               │
└────────────────────────────────────────────────────────┘
         ▲       ▲         ▲         ▲       ▲
         │       │         │         │       │
    ┌────┴─┐ ┌───┴──┐ ┌────┴──┐ ┌───┴──┐ ┌─┴───┐
    │User  │ │Order │ │Role   │ │Company│ │Addr │
    │Service│ │Service│ │Service│ │Service│ │Service│
    └──────┘ └──────┘ └───────┘ └───────┘ └─────┘

Each service extends CrudService and adds:
  + Custom finder methods
  + Business logic
  + Validation
  + Error handling
```

## Entity Relationship Diagram

```
┌────────────────┐         1:1          ┌──────────────┐
│     User       │◄──────────────────────│   Address    │
│                │                       │              │
│ • id (PK)      │                       │ • id (PK)    │
│ • email        │                       │ • city       │
│ • firstName    │                       │ • country    │
│ • lastName     │                       │ • zipCode    │
│ • age          │                       │ • latitude   │
│ • active       │                       │ • longitude  │
└────────┬───────┘                       └──────────────┘
         │
         │ M:1 (Many-to-One)
         │
         ▼
┌────────────────┐
│    Company     │
│                │
│ • id (PK)      │
│ • name         │
│ • industry     │
│ • website      │
└────────────────┘


┌────────────────┐         1:M          ┌──────────────┐
│     User       │───────────────────────►│   Order      │
│                │                       │              │
│                │                       │ • id (PK)    │
│                │                       │ • orderNumber│
│                │                       │ • amount     │
│                │                       │ • status     │
└────────┬───────┘                       └──────────────┘
         │
         │ M:M (Many-to-Many)
         │ via join table: user_roles
         │
         ▼
┌────────────────┐
│      Role      │
│                │
│ • id (PK)      │
│ • name         │
│ • description  │
└────────────────┘


┌────────────────┐         1:M          ┌──────────────┐
│     User       │───────────────────────►│  Phone       │
│                │                       │ Numbers      │
│                │ @ElementCollection    │ (Collection) │
└────────────────┘                       └──────────────┘
```

## Request/Response Flow

```
┌─────────────────────────────────────────────┐
│ HTTP REQUEST                                │
│ POST /api/v1/users                          │
│ Content-Type: application/json              │
│                                             │
│ {                                           │
│   "firstName": "John",                      │
│   "email": "john@example.com",              │
│   "age": 30,                                │
│   "active": true                            │
│ }                                           │
└────────────────┬────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────┐
│ UserController.createUser()                 │
│ • Receives @RequestBody User                │
│ • Calls userService.create(user)            │
│ • Returns ResponseEntity<ApiResponse<User>> │
└────────────────┬────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────┐
│ UserServiceImpl.create()                     │
│ • @Transactional                            │
│ • Calls userRepository.save(user)           │
│ • Logs: "Creating user with email: john@..." 
│ • Returns saved User                        │
└────────────────┬────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────┐
│ UserRepository.save()                       │
│ • JpaRepository implementation              │
│ • Executes: INSERT INTO users ...           │
│ • Returns User with generated ID            │
└────────────────┬────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────┐
│ HTTP RESPONSE (201 Created)                 │
│                                             │
│ {                                           │
│   "success": true,                          │
│   "message": "User created successfully",   │
│   "data": {                                 │
│     "id": 1,                                │
│     "firstName": "John",                    │
│     "email": "john@example.com",            │
│     "age": 30,                              │
│     "active": true,                         │
│     ...                                     │
│   },                                        │
│   "timestamp": "2026-02-17T20:00:00"        │
│ }                                           │
└─────────────────────────────────────────────┘
```

## Pagination Architecture

```
Request: GET /api/v1/users?page=0&size=20&sort=id,desc

         │
         ▼
┌──────────────────────────────┐
│ @PageableDefault            │
│ size=20, page=0             │
│ sort=id, direction=DESC     │
└──────────┬───────────────────┘
           │
           ▼
┌──────────────────────────────┐
│ Spring Data Pageable        │
│ • pageNumber: 0             │
│ • pageSize: 20              │
│ • Sort: id DESC             │
└──────────┬───────────────────┘
           │
           ▼
┌──────────────────────────────┐
│ UserServiceImpl.getAll()     │
│ PageRequest.of(0, 20)       │
│ userRepository.findAll(pg)  │
└──────────┬───────────────────┘
           │
           ▼
┌──────────────────────────────┐
│ SQL Query                   │
│ SELECT * FROM users         │
│ ORDER BY id DESC            │
│ LIMIT 20 OFFSET 0           │
└──────────┬───────────────────┘
           │
           ▼
┌──────────────────────────────┐
│ Spring Data Page<User>      │
│ • content: [20 users]       │
│ • totalElements: 150        │
│ • totalPages: 8             │
│ • currentPage: 0            │
│ • hasNext: true             │
│ • hasPrevious: false        │
└──────────────────────────────┘
```

## Transaction Management

```
┌─────────────────────────────────────────┐
│ @Transactional                          │
│ (Write Operations)                      │
└────────────────┬────────────────────────┘
                 │
         ┌───────┴────────┐
         │                │
         ▼                ▼
    BEGIN TX         SUCCESS
         │                │
    Execute         COMMIT TX
    Write Ops            │
         │            ▼
    Any Error?      Return Result
         │
    YES ▼
    ROLLBACK TX
         │
         ▼
    Throw Exception
         │
         ▼
    Response (Error)


┌─────────────────────────────────────────┐
│ @Transactional(readOnly=true)           │
│ (Read Operations - OPTIMIZED)           │
└────────────────┬────────────────────────┘
                 │
         ┌───────┴──────────┐
         │                  │
         ▼                  ▼
    BEGIN TX          Query Optimization
    (read-only)       (No TX overhead)
         │                  │
    Execute              ▼
    Read Ops        Faster Results
         │                  │
         ▼                  ▼
    Return Data    COMMIT/ROLLBACK
                   (Automatic)
```

## Component Interaction Flow

```
                        Client
                          │
        ┌─────────────────┼─────────────────┐
        │                 │                 │
        ▼                 ▼                 ▼
    UserController   OrderController  CompanyController
        │                 │                 │
        └─────────────────┼─────────────────┘
                          │
        ┌─────────────────┼─────────────────┐
        │                 │                 │
        ▼                 ▼                 ▼
    UserService      OrderService    CompanyService
        │                 │                 │
        └─────────────────┼─────────────────┘
                          │
        ┌─────────────────┼─────────────────┐
        │                 │                 │
        ▼                 ▼                 ▼
   UserRepository  OrderRepository  CompanyRepository
        │                 │                 │
        └─────────────────┼─────────────────┘
                          │
                          ▼
                      Database
                   (MySQL Server)
```

This architecture ensures:
✅ Clean separation of concerns
✅ Easy testing and maintenance
✅ Scalability and flexibility
✅ Code reusability through generics
✅ Transaction safety
✅ Comprehensive error handling

