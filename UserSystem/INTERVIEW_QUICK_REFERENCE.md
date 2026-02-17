# 🎯 QUICK INTERVIEW REFERENCE CARD
## One-Liner Explanations & Code Snippets

---

## 📌 SPRING CORE ANNOTATIONS

| Annotation | Purpose | Example |
|---|---|---|
| `@SpringBootApplication` | Entry point; combines @Configuration + @ComponentScan + @EnableAutoConfiguration | `public class DemoApplication { public static void main(String[] args) { SpringApplication.run(DemoApplication.class, args); } }` |
| `@RestController` | REST endpoint; auto-serializes to JSON/XML; combines @Controller + @ResponseBody | `@RestController @RequestMapping("/api/users") public class UserController { }` |
| `@Service` | Business logic layer; Spring-managed component | `@Service public class UserServiceImpl implements UserService { }` |
| `@Repository` | Data access layer; enables Spring Data JPA proxy generation | `public interface UserRepository extends JpaRepository<User, Long> { }` |
| `@Component` | Generic Spring-managed component; parent of @Service, @Repository, @Controller | `@Component public class MyComponent { }` |
| `@Configuration` | Marks class as source of bean definitions; contains @Bean methods | `@Configuration public class AppConfig { }` |
| `@Bean` | Explicitly defines bean; returns object from @Configuration class | `@Bean public UserService userService() { return new UserServiceImpl(); }` |
| `@Autowired` | Dependency injection by type; field, constructor, or setter injection | `@Autowired private UserRepository userRepository;` |
| `@Qualifier` | Specifies which bean implementation to inject when multiple exist | `@Autowired @Qualifier("userRepositoryImpl") private UserRepository repo;` |
| `@Value` | Injects property values from application.properties/application.yml | `@Value("${app.name}") private String appName;` |
| `@PropertySource` | Loads external properties file | `@PropertySource("classpath:custom.properties")` |
| `@Profile` | Conditional bean registration based on active profile (dev, prod, test) | `@Configuration @Profile("production") public class ProdConfig { }` |

---

## 🔗 WEB REQUEST HANDLING

| Annotation | Purpose | Example |
|---|---|---|
| `@RequestMapping` | Maps HTTP requests to handler methods; supports GET, POST, PUT, DELETE | `@RequestMapping(value = "/api/users", method = RequestMethod.GET)` |
| `@GetMapping` | Shorthand for @RequestMapping with GET method | `@GetMapping("/{id}") public User getUser(@PathVariable Long id) { }` |
| `@PostMapping` | Shorthand for @RequestMapping with POST method | `@PostMapping public ApiResponse<User> createUser(@RequestBody User user) { }` |
| `@PutMapping` | Shorthand for @RequestMapping with PUT method | `@PutMapping("/{id}") public User updateUser(@PathVariable Long id, @RequestBody User user) { }` |
| `@DeleteMapping` | Shorthand for @RequestMapping with DELETE method | `@DeleteMapping("/{id}") public void deleteUser(@PathVariable Long id) { }` |
| `@RequestBody` | Binds HTTP request body to method parameter; auto-deserializes JSON to object | `public ResponseEntity<User> createUser(@RequestBody User user) { }` |
| `@RequestParam` | Extracts query parameter from URL; optional by default | `public List<User> search(@RequestParam String email, @RequestParam(required=false) Integer age) { }` |
| `@PathVariable` | Extracts value from URI path segment | `public User getUser(@PathVariable Long id) { } // /api/users/123` |
| `@RequestHeader` | Extracts HTTP header value | `public User get(@RequestHeader("Authorization") String token) { }` |
| `@CookieValue` | Extracts cookie value | `public void setCookie(@CookieValue String sessionId) { }` |
| `@ModelAttribute` | Binds form data to object; useful for form submissions | `public String submit(@ModelAttribute UserForm form) { }` |
| `@ResponseStatus` | Sets HTTP response status code | `@ResponseStatus(HttpStatus.CREATED) public User create(@RequestBody User user) { }` |
| `@ResponseBody` | Serializes return value to JSON/XML; auto in @RestController | `@ResponseBody public User getUser(@PathVariable Long id) { }` |
| `@RestControllerAdvice` | Global exception handler; centralized error handling | `@RestControllerAdvice public class GlobalExceptionHandler { }` |
| `@ExceptionHandler` | Handles specific exceptions in controller or @RestControllerAdvice | `@ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity handle(...) { }` |

---

## 🗄️ JPA/HIBERNATE ANNOTATIONS

| Annotation | Purpose | Example |
|---|---|---|
| `@Entity` | Marks class as JPA entity; maps to database table | `@Entity @Table(name="users") public class User { }` |
| `@Table` | Customizes table name, schema, indexes, constraints | `@Table(name="users", uniqueConstraints=@UniqueConstraint(columnNames="email"))` |
| `@Id` | Marks field as primary key; required for every entity | `@Id private Long id;` |
| `@GeneratedValue` | Specifies PK generation: IDENTITY, SEQUENCE, TABLE, UUID | `@GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;` |
| `@Column` | Customizes column: name, nullable, unique, length, precision | `@Column(nullable=false, unique=true, length=100) private String email;` |
| `@Enumerated` | Maps enum to column: STRING (name) or ORDINAL (index); STRING preferred | `@Enumerated(EnumType.STRING) private Gender gender; // Stores 'MALE'/'FEMALE'` |
| `@Temporal` | Maps temporal types: DATE, TIME, TIMESTAMP (for java.util.Date) | `@Temporal(TemporalType.TIMESTAMP) private Date createdAt;` |
| `@Lob` | Large object; BLOB for byte[] or CLOB for String/char[] | `@Lob private String description;` |
| `@Transient` | Excludes field from persistence; not mapped to database | `@Transient private String tempField;` |
| `@Version` | Optimistic locking field; auto-incremented on update | `@Version private Long version; // Prevents concurrent update conflicts` |
| `@OneToOne` | One-to-one relationship; one User has one Address | `@OneToOne(cascade=CascadeType.ALL) @JoinColumn(name="address_id") private Address address;` |
| `@OneToMany` | One-to-many relationship; one User has many Orders | `@OneToMany(mappedBy="user", cascade=CascadeType.ALL) private List<Order> orders;` |
| `@ManyToOne` | Many-to-one relationship; many Users in one Company | `@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="company_id") private Company company;` |
| `@ManyToMany` | Many-to-many relationship; Users have Roles, Roles have Users | `@ManyToMany @JoinTable(name="user_roles", ...) private Set<Role> roles;` |
| `@JoinColumn` | Specifies foreign key column name | `@JoinColumn(name="company_id") private Company company;` |
| `@JoinTable` | Configures junction table for @ManyToMany | `@JoinTable(name="user_roles", joinColumns=@JoinColumn(name="user_id"), ...)` |
| `@ElementCollection` | Simple collection of values; stored in separate table | `@ElementCollection @CollectionTable(name="user_phones", ...) private Set<String> phones;` |
| `@Embeddable` | Reusable component; embedded in parent entity; no separate table | `@Embeddable public class Address { String city; }` |
| `@Embedded` | Embeds @Embeddable object; no foreign key | `@Embedded private Address address;` |
| `@PrimaryKeyJoinColumn` | Specifies PK column for inheritance; child uses parent's PK | `@PrimaryKeyJoinColumn(name="user_id")` |
| `@NamedQuery` | Predefined JPQL query; executed with EntityManager | `@NamedQuery(name="User.findByEmail", query="SELECT u FROM User u WHERE u.email=?1")` |
| `@Query` | Custom JPQL/native query in repository method | `@Query("SELECT u FROM User u WHERE u.email=?1") User findByEmail(String email);` |
| `@Modifying` | Marks @Query as INSERT/UPDATE/DELETE; requires @Transactional | `@Modifying @Query("UPDATE User u SET u.active=false WHERE u.id=?1")` |

---

## 🔄 RELATIONSHIP MAPPING CHEAT SHEET

```
┌─────────────────────────────────────────────────────────────────┐
│                    JPA RELATIONSHIPS                            │
├─────────────────────────────────────────────────────────────────┤
│ ONE-TO-ONE: User ──1:1──> Address                              │
│ • One user has exactly one address                              │
│ • Owning side: @OneToOne + @JoinColumn                          │
│ • Inverse side: @OneToOne(mappedBy="address")                   │
│ • Cascade: CascadeType.ALL (delete user → delete address)       │
│                                                                  │
│ ONE-TO-MANY: User ──1:Many──> Orders                           │
│ • One user has multiple orders                                  │
│ • Owning side: Orders has @ManyToOne + @JoinColumn              │
│ • Inverse side: User @OneToMany(mappedBy="user")                │
│ • Orphan Removal: orphanRemoval=true (remove from list → delete) │
│                                                                  │
│ MANY-TO-ONE: Orders ──Many:1──> User                           │
│ • Many orders belong to one user                                │
│ • Always owns the relationship (has @JoinColumn)                │
│ • FetchType: Default EAGER (explicit use LAZY)                  │
│                                                                  │
│ MANY-TO-MANY: Users ──Many:Many──> Roles                       │
│ • Multiple users can have multiple roles                        │
│ • Requires junction table (user_roles)                          │
│ • Owning side: @ManyToMany + @JoinTable                         │
│ • Inverse side: @ManyToMany(mappedBy="roles")                   │
│                                                                  │
│ ELEMENT COLLECTION: User ──1:Many──> PhoneNumbers              │
│ • Collection of simple types (String, Integer, Enum)           │
│ • No separate entity; stored in separate table                  │
│ • Usage: Phone numbers, tags, addresses, emails                │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🏗️ LOMBOK ANNOTATIONS (BOILERPLATE REDUCTION)

| Annotation | Generates | Example |
|---|---|---|
| `@Getter` | Getter methods for all fields | `@Getter public class User { private String email; } // Generates getEmail()` |
| `@Setter` | Setter methods for all fields | `@Setter public class User { private String email; } // Generates setEmail()` |
| `@NoArgsConstructor` | Constructor with no parameters; required by JPA | `@NoArgsConstructor public class User { } // public User() { }` |
| `@AllArgsConstructor` | Constructor with all fields as parameters | `@AllArgsConstructor public class User { } // public User(Long id, String email, ...)` |
| `@RequiredArgsConstructor` | Constructor with final fields as parameters; enables DI | `@RequiredArgsConstructor public class Service { private final Repo repo; }` |
| `@Builder` | Builder pattern; fluent object creation | `@Builder public class User { } // User.builder().email("test").age(30).build()` |
| `@ToString` | Generates toString() method | `@ToString public class User { } // User(id=1, email=john@example.com, ...)` |
| `@EqualsAndHashCode` | Generates equals() and hashCode() | `@EqualsAndHashCode public class User { }` |
| `@Data` | Combines @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor | `@Data public class User { } // All of above methods` |
| `@Slf4j` | Auto-generates logger instance | `@Slf4j public class Service { } // Use: log.info("message")` |
| `@Log4j2` | Auto-generates Log4j2 logger | `@Log4j2 public class Service { } // Use: log.info("message")` |
| `@Value` | Immutable class; all fields are final, private; only getters generated | `@Value public class Address { private String city; } // Immutable` |

---

## 📡 SPRING DATA JPA ANNOTATIONS

| Annotation | Purpose | Example |
|---|---|---|
| `@Repository` | Marks interface as repository; Spring generates proxy | `@Repository public interface UserRepository extends JpaRepository<User, Long> { }` |
| `@Query` | Custom JPQL/native query | `@Query("SELECT u FROM User u WHERE u.email = ?1") User findByEmail(String email);` |
| `@Param` | Names query parameters; improves readability | `@Query("SELECT u FROM User u WHERE u.email = :email") User findByEmail(@Param("email") String email);` |
| `@Modifying` | Marks @Query as INSERT/UPDATE/DELETE; requires @Transactional | `@Modifying @Query("DELETE FROM User WHERE id = ?1") void deleteById(Long id);` |
| `@Transactional` | Makes method transactional; auto-commit on success, rollback on exception | `@Transactional public User save(User user) { return repo.save(user); }` |
| `@PageableDefault` | Sets default pagination parameters | `public Page<User> getAll(@PageableDefault(size=20, page=0) Pageable pageable) { }` |
| `@Lock` | Optimistic or pessimistic locking | `@Lock(LockModeType.OPTIMISTIC) User findById(Long id);` |

---

## 🎯 SWAGGER/OPENAPI ANNOTATIONS

| Annotation | Purpose | Example |
|---|---|---|
| `@Tag` | Groups endpoints in Swagger UI | `@RestController @Tag(name="User Management") public class UserController { }` |
| `@Operation` | Documents endpoint operation | `@GetMapping @Operation(summary="Get user by ID", description="Fetch specific user") public User getUser(@PathVariable Long id) { }` |
| `@Parameter` | Documents parameter | `@GetMapping public Page<User> getAll(@ParameterObject Pageable pageable) { }` |
| `@Schema` | Customizes field/parameter documentation | `@Schema(description="User email", example="john@example.com") private String email;` |
| `@ApiResponse` | Documents HTTP response | `@ApiResponse(responseCode="200", description="Success") @ApiResponse(responseCode="404", description="Not found")` |
| `@Hidden` | Hides endpoint from Swagger UI | `@GetMapping @Hidden public User internalMethod() { }` |
| `@Deprecated` | Marks endpoint as deprecated | `@GetMapping @Deprecated(since="2.0") public User oldMethod() { }` |

---

## 🔐 TRANSACTION CONCEPTS

```java
// TRANSACTION PROPAGATION
@Transactional(propagation = Propagation.REQUIRED)      // Default: use existing or create new
@Transactional(propagation = Propagation.REQUIRES_NEW)  // Always create new transaction
@Transactional(propagation = Propagation.MANDATORY)     // Requires existing transaction
@Transactional(propagation = Propagation.SUPPORTS)      // Use if exists, none if not
@Transactional(propagation = Propagation.NOT_SUPPORTED) // Non-transactional execution
@Transactional(propagation = Propagation.NEVER)         // Fail if transaction exists

// ISOLATION LEVELS
@Transactional(isolation = Isolation.DEFAULT)           // DB default
@Transactional(isolation = Isolation.READ_UNCOMMITTED)  // Dirty reads possible
@Transactional(isolation = Isolation.READ_COMMITTED)    // No dirty reads
@Transactional(isolation = Isolation.REPEATABLE_READ)   // No dirty/phantom reads
@Transactional(isolation = Isolation.SERIALIZABLE)      // Highest isolation; slowest

// ROLLBACK BEHAVIOR
@Transactional                                          // Rollback on RuntimeException/Error
@Transactional(noRollbackFor = {IOException.class})     // Don't rollback for IOException
@Transactional(rollbackFor = {Exception.class})         // Rollback for checked exception

// READ-ONLY OPTIMIZATION
@Transactional(readOnly = true)                         // Query only; optimized; no flush
```

---

## 🚀 COMMON PATTERNS & BEST PRACTICES

| Pattern | Explanation | Example |
|---|---|---|
| **Service Layer Pattern** | Business logic separated from controllers; promotes reusability | `@Service public class UserService { @Autowired private UserRepository repo; }` |
| **Repository Pattern** | Data access abstraction; enables easy switching between databases | `public interface UserRepository extends JpaRepository<User, Long> { }` |
| **Constructor Injection** | Dependencies injected via constructor; immutable; testable | `@RequiredArgsConstructor public class Service { private final Repository repo; }` |
| **Builder Pattern** | Fluent object creation; avoids telescoping constructors | `User.builder().email("test").age(30).build()` |
| **Global Exception Handler** | Centralized error handling; consistent responses | `@RestControllerAdvice public class GlobalExceptionHandler { }` |
| **Pagination Pattern** | Results returned in chunks; prevents memory issues | `Page<User> users = repo.findAll(PageRequest.of(0, 20))` |
| **Lazy Loading** | Related data loaded on demand; improves performance | `@ManyToOne(fetch=FetchType.LAZY) private Company company;` |
| **DTO Pattern** | Transfer data between layers; hides internal details | `public class UserDTO { String email; Integer age; }` |
| **Entity Graph** | Declarative eager loading; solves N+1 problem | `@EntityGraph(attributePaths = {"company", "roles"})` |
| **Specification Pattern** | Dynamic query building; complex filtering | `Specification<User> spec = ...; repo.findAll(spec)` |

---

## ⚠️ COMMON PITFALLS & SOLUTIONS

| Problem | Cause | Solution |
|---|---|---|
| **LazyInitializationException** | Accessing lazy property outside transaction | Access inside @Transactional or use join fetch |
| **N+1 Query Problem** | Loading parent + accessing child in loop | Use join fetch or entity graph |
| **Circular Dependencies** | A depends on B, B depends on A | Use @Lazy or ObjectProvider<T> |
| **Stale Data** | Caching without refresh | Use @Version for optimistic locking |
| **Deadlock** | Multiple transactions waiting on same resource | Order operations consistently |
| **Memory Leak** | Session/Transaction not closed | Use @Transactional to auto-manage |
| **Cascade Overkill** | CascadeType.ALL causes unexpected deletes | Use minimal cascade; explicit orphanRemoval |
| **Eager Loading Hell** | Loading unneeded data; poor performance | Use LAZY by default; explicit join fetch when needed |

---

## 💡 QUICK INTERVIEW ANSWERS (30 Seconds Each)

**Q: What's the difference between @OneToMany and @ManyToOne?**  
A: @ManyToOne is the owning side (has foreign key, use FetchType.LAZY); @OneToMany is inverse side (no FK, use mappedBy). One user has many orders (@OneToMany on User), one order belongs to one user (@ManyToOne on Order).

**Q: How to prevent N+1 query problem?**  
A: Use join fetch: `@Query("SELECT u FROM User u JOIN FETCH u.company")` or lazy load intentionally. Avoid accessing lazy properties in loops.

**Q: Why use constructor injection instead of @Autowired on fields?**  
A: Constructor injection is immutable (final fields), testable (pass mocks), and makes dependencies explicit. Field injection is convenient but harder to test.

**Q: What's @Transactional and why important?**  
A: Marks method as transactional; all DB operations succeed together or rollback together. Prevents partial updates. Use `readOnly=true` for query optimization.

**Q: How to handle LazyInitializationException?**  
A: Access lazy property inside @Transactional, or use join fetch: `@Query("SELECT u FROM User u JOIN FETCH u.company")`, or set FetchType.EAGER.

**Q: What's the purpose of @ElementCollection?**  
A: Maps simple collections (String, Integer, Enum) without creating separate entity; stored in separate table. Use for phone numbers, tags, emails.

**Q: Explain cascade and orphanRemoval?**  
A: cascade=CascadeType.ALL makes parent operations cascade to children. orphanRemoval=true deletes child when removed from collection. Use together for owned entities.

**Q: Why use @Service and @Repository instead of @Component?**  
A: Better semantics and easier to understand code layers. Spring can add aspect logic per layer. @Repository enables exception translation.

**Q: What's the difference between LAZY and EAGER loading?**  
A: LAZY loads data on demand (good for performance, prevents unnecessary queries); EAGER loads immediately (can cause N+1 problem). Default: LAZY for @ManyToOne, EAGER for @OneToOne.

**Q: How to make method read-only for optimization?**  
A: `@Transactional(readOnly=true)` tells Hibernate not to track changes, skip flush, use lower isolation level. Perfect for query-only methods.

---

**Last Updated**: February 17, 2026  
**Total Items**: 100+  
**Interview Ready**: ✅

