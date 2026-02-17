# DTO & Mapper Architecture Documentation

## Overview
This document explains the DTO (Data Transfer Object) and Mapper architecture implemented in the User System project following production standards.

---

## Why DTOs?

### Benefits
1. **Encapsulation**: Hide internal entity structure from API consumers
2. **Security**: Prevent exposing sensitive data (passwords, internal IDs, relationships)
3. **Flexibility**: API contract independent from database schema
4. **Performance**: Return only necessary data; reduce JSON payload size
5. **Maintainability**: Changes to entity structure don't break API consumers

---

## DTO Structure

### AddressDTO
- Exposes: id, street, city, state, country, zipCode, latitude, longitude
- Hides: Reverse relationship to User entity

### CompanyDTO
- Exposes: id, name, industry, registrationNumber, website, employeeCount
- Hides: List of users (prevents circular reference)

### RoleDTO
- Exposes: id, name, description
- Hides: Set of users (prevents circular reference)

### OrderDTO
- Exposes: id, orderNumber, amount, orderDate, status, userId, userName
- Hides: Full User entity (provides only ID and name for reference)

### UserDTO (Main DTO)
- Exposes:
  - Basic info: id, firstName, lastName, email, age, active, gender, createdAt
  - Related entities: AddressDTO, CompanyDTO, Set<RoleDTO>
  - Collections: phoneNumbers (Set<String>)
  - Aggregations: orderCount, totalOrderAmount
- Hides: 
  - Password (security)
  - Full orders list (use separate endpoint)
  - User relationships from Company/Role (prevents circular reference)

---

## Mapper Architecture

### EntityMapper Interface
Defines contract for entity-to-DTO conversions:
- `userToUserDTO(User)` → UserDTO
- `userToUserDTOWithOrders(User)` → UserDTO with order details
- `addressToAddressDTO(Address)` → AddressDTO
- `companyToCompanyDTO(Company)` → CompanyDTO
- `roleToRoleDTO(Role)` → RoleDTO
- `orderToOrderDTO(Order)` → OrderDTO
- And reverse mappings (DTO to Entity)

### EntityMapperImpl Component
Implementation with:
- Null checks and logging
- Helper methods for complex transformations
- Calculation of aggregated fields (orderCount, totalOrderAmount)
- Proper handling of circular references

---

## Usage in Controllers

### Pattern
```java
@RestController
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;
    private final EntityMapper entityMapper;  // Inject mapper
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUser(@PathVariable Long id) {
        User user = userService.getById(id);
        return ResponseEntity.ok(
            ApiResponse.success("User fetched", entityMapper.userToUserDTO(user))
        );
    }
}
```

### For Collections
```java
@GetMapping
public ResponseEntity<ApiResponse<Page<UserDTO>>> getAllUsers(Pageable pageable) {
    Page<User> users = userService.getAll(...);
    Page<UserDTO> userDTOs = users.map(entityMapper::userToUserDTO);
    return ResponseEntity.ok(ApiResponse.success("Users fetched", userDTOs));
}
```

---

## Production Standards Applied

### 1. Null Safety
```java
if (entity == null) {
    log.debug("Entity is null, returning null DTO");
    return null;
}
```

### 2. Logging
```java
log.debug("Converting User entity (ID: {}) to UserDTO", user.getId());
```

### 3. Stream Processing
```java
return roles.stream()
    .map(this::roleToRoleDTO)
    .collect(Collectors.toSet());
```

### 4. Helper Methods
```java
private Set<RoleDTO> rolesToRoleDTOs(Set<Role> roles)
private Double calculateTotalOrderAmount(List<Order> orders)
```

### 5. API Documentation
```java
@Schema(description = "User information")
public class UserDTO {
    @Schema(description = "User ID", example = "1")
    private Long id;
}
```

---

## Circular Reference Prevention

### Problem
```
User ← → Company (User has company, Company has users)
User ← → Role (User has roles, Role has users)
User ← → Order (User has orders, Order has user)
```

### Solution in DTOs
1. CompanyDTO: Excludes List<UserDTO>
2. RoleDTO: Excludes Set<UserDTO>
3. OrderDTO: Includes only userId and userName (not full User)
4. UserDTO: Includes AddressDTO, CompanyDTO, Set<RoleDTO> (one-way references)

---

## Data Aggregation in DTOs

### UserDTO Includes
- `orderCount`: Long - Count of user's orders
- `totalOrderAmount`: Double - Sum of all order amounts

**Purpose**: Provide useful metadata without exposing full orders list

**Implementation**:
```java
.orderCount(user.getOrders() != null ? (long) user.getOrders().size() : 0L)
.totalOrderAmount(calculateTotalOrderAmount(user.getOrders()))
```

---

## Testing DTOs

### Example: Verify UserDTO Structure
```java
@Test
public void testUserToUserDTO() {
    User user = User.builder()
        .id(1L)
        .firstName("John")
        .email("john@example.com")
        .build();
    
    UserDTO userDTO = entityMapper.userToUserDTO(user);
    
    assertNotNull(userDTO);
    assertEquals(1L, userDTO.getId());
    assertEquals("John", userDTO.getFirstName());
    // Password should NOT be present in DTO
}
```

---

## Best Practices

1. ✅ Always use DTOs in API responses
2. ✅ Inject EntityMapper in controllers
3. ✅ Use `.map(mapper::method)` for Page/Stream collections
4. ✅ Add @Schema annotations for API documentation
5. ✅ Log conversions for debugging
6. ✅ Check for null in mapper methods
7. ✅ Use helper methods for complex mappings
8. ✅ Prevent circular references by not including full entity relationships

---

## File Structure

```
src/main/java/com/vanni/us/
├── dto/
│   ├── AddressDTO.java
│   ├── CompanyDTO.java
│   ├── RoleDTO.java
│   ├── OrderDTO.java
│   └── UserDTO.java
├── mapper/
│   ├── EntityMapper.java       (Interface)
│   └── EntityMapperImpl.java    (Implementation)
├── entity/                      (Unchanged)
├── controller/
│   ├── UserController.java      (Updated to use DTOs)
│   └── ... other controllers    (Follow same pattern)
└── service/                     (Unchanged - returns entities)
```

---

## Next Steps for Other Controllers

Apply the same pattern to:
1. AddressController - Use AddressDTO
2. CompanyController - Use CompanyDTO
3. RoleController - Use RoleDTO
4. OrderController - Use OrderDTO

Each controller should:
- Inject EntityMapper
- Return DTO types in ResponseEntity
- Use mapper.toDTO() in methods
- Use .map(mapper::toDTO) for collections

---

**Created**: February 17, 2026  
**Standard**: Production-Ready  
**Status**: ✅ Implemented for User APIs

