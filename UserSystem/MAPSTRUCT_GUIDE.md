# MapStruct Configuration & Usage Guide

## Overview
MapStruct is a code generation library that greatly simplifies the implementation of mappings between Java beans. It generates mapper implementations at compile-time automatically via annotation processors.

**Version**: 1.5.5.Final  
**Spring Integration**: Spring Component Model  
**Status**: Production Ready

---

## Why MapStruct?

### Advantages over Manual Mapping
1. **Zero Runtime Overhead**: Mappers are generated at compile time, not reflection-based
2. **Type Safety**: Compile-time checks catch mapping errors early
3. **Performance**: Fast as hand-written code (simple getter/setter calls)
4. **Easy Maintenance**: Changes to entities automatically update mapper
5. **Less Boilerplate**: No manual mapper implementation needed
6. **IDE Support**: Full IntelliSense support in IDEs

### Performance Comparison
```
Manual Mapper (EntityMapperImpl):  Uses reflection, stream operations
MapStruct Generated Mapper:        Direct getter/setter calls (faster)
Reflection-Based (dozer, modelmapper): Slowest, runtime penalty
```

---

## MapStruct Configuration

### Maven Configuration

**Dependency**:
```xml
<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.5.5.Final</version>
</dependency>
```

**Compiler Plugin Configuration**:
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.11.0</version>
    <configuration>
        <source>21</source>
        <target>21</target>
        <annotationProcessorPaths>
            <path>
                <groupId>org.mapstruct</groupId>
                <artifactId>mapstruct-processor</artifactId>
                <version>1.5.5.Final</version>
            </path>
            <!-- Also include Lombok processor -->
            <path>
                <groupId>org.projectlombok</groupId>
                <artifactId>lombok</artifactId>
                <version>${lombok.version}</version>
            </path>
        </annotationProcessorPaths>
        <compilerArgs>
            <!-- Spring component model = @Component bean -->
            <compilerArg>-Amapstruct.defaultComponentModel=spring</compilerArg>
            <!-- Ignore unmapped properties (optional) -->
            <compilerArg>-Amapstruct.unmappedTargetPolicy=IGNORE</compilerArg>
        </compilerArgs>
    </configuration>
</plugin>
```

---

## MapStruct Mapper Implementations

### 1. Simple Mapper: AddressMapper

```java
@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDTO toDTO(Address address);
    Address toEntity(AddressDTO addressDTO);
}
```

**Generated Code** (automatically at compile time):
```java
@Component
public class AddressMapperImpl implements AddressMapper {
    @Override
    public AddressDTO toDTO(Address address) {
        if (address == null) return null;
        
        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setId(address.getId());
        addressDTO.setStreet(address.getStreet());
        addressDTO.setCity(address.getCity());
        // ... etc
        
        return addressDTO;
    }
}
```

### 2. Mapper with Nested Objects: UserMapper

```java
@Mapper(componentModel = "spring", uses = {AddressMapper.class, CompanyMapper.class, RoleMapper.class})
public interface UserMapper {
    @Mapping(target = "orderCount", expression = "java(...)")
    @Mapping(target = "totalOrderAmount", expression = "java(...)")
    UserDTO toDTO(User user);
    
    User toEntity(UserDTO userDTO);
    
    default Double calculateTotalOrderAmount(List<Order> orders) {
        // Custom logic
    }
}
```

**Key Features**:
- `uses = {...}`: Injects other mappers for nested object conversion
- `@Mapping`: Custom field mappings
- `expression`: Custom Java expressions for complex logic
- `default` methods: Custom conversion logic

### 3. Mapper with Custom Expressions: OrderMapper

```java
@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", expression = "java(order.getUser() != null ? order.getUser().getFirstName() + \" \" + order.getUser().getLastName() : null)")
    OrderDTO toDTO(Order order);
    
    @Mapping(target = "user", ignore = true)
    Order toEntity(OrderDTO orderDTO);
}
```

---

## Generated Mapper Files

After compilation, MapStruct generates implementation files:

```
target/generated-sources/annotations/
├── AddressMapperImpl.java
├── CompanyMapperImpl.java
├── RoleMapperImpl.java
├── OrderMapperImpl.java
└── UserMapperImpl.java
```

These are **normal Java classes** with no reflection or bytecode manipulation!

---

## Usage in Controllers

### Simple Usage
```java
@RestController
@RequiredArgsConstructor
public class AddressController {
    private final AddressMapper addressMapper;  // Injected as @Component
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AddressDTO>> getAddress(@PathVariable Long id) {
        Address address = addressService.getById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Success", addressMapper.toDTO(address))
        );
    }
}
```

### Mapping Collections
```java
@GetMapping
public ResponseEntity<ApiResponse<Page<AddressDTO>>> getAllAddresses(Pageable pageable) {
    Page<Address> addresses = addressService.getAll(pageable);
    Page<AddressDTO> dtos = addresses.map(addressMapper::toDTO);
    return ResponseEntity.ok(ApiResponse.success("Success", dtos));
}
```

### Mapping Lists
```java
@GetMapping("/city/{city}")
public ResponseEntity<ApiResponse<List<AddressDTO>>> getByCity(@PathVariable String city) {
    List<Address> addresses = addressService.findByCity(city);
    List<AddressDTO> dtos = addresses.stream()
        .map(addressMapper::toDTO)
        .collect(Collectors.toList());
    return ResponseEntity.ok(ApiResponse.success("Success", dtos));
}
```

---

## MapStruct Annotations

### @Mapper
```java
@Mapper(
    componentModel = "spring",      // Generates @Component bean
    uses = {OtherMapper.class},     // Injects other mappers
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
```

### @Mapping
```java
// Simple field mapping with source
@Mapping(source = "dtoField", target = "entityField")

// Map from nested property
@Mapping(source = "user.id", target = "userId")

// Custom expression
@Mapping(target = "fullName", expression = "java(dto.getFirstName() + \" \" + dto.getLastName())")

// Ignore field
@Mapping(target = "password", ignore = true)

// Use custom conversion method
@Mapping(target = "createdDate", qualifiedByName = "mapDate")
```

### @Named
```java
@Named("mapDate")
public LocalDateTime mapString(String date) {
    return LocalDateTime.parse(date);
}
```

---

## Best Practices

### 1. One Mapper Per Entity
```java
AddressMapper → Address ↔ AddressDTO
CompanyMapper → Company ↔ CompanyDTO
UserMapper → User ↔ UserDTO
```

### 2. Use Composition for Complex Mappings
```java
@Mapper(componentModel = "spring", uses = {AddressMapper.class, CompanyMapper.class})
public interface UserMapper {
    UserDTO toDTO(User user);
}
```

### 3. Ignore Sensitive Fields
```java
@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "password", ignore = true)
    UserDTO toDTO(User user);
}
```

### 4. Use Expressions for Custom Logic
```java
@Mapping(target = "totalOrderAmount", expression = "java(calculateTotal(user.getOrders()))")
UserDTO toDTO(User user);

default Double calculateTotal(List<Order> orders) {
    return orders.stream()
        .mapToDouble(Order::getAmount)
        .sum();
}
```

### 5. Handle Circular References
```java
// CompanyDTO excludes users list
// RoleDTO excludes users set
// OrderDTO includes only userId (not full User)
// UserDTO includes Company (but Company doesn't include Users)
```

---

## Common Issues & Solutions

### Issue 1: Mapper Not Found at Runtime
**Solution**: Ensure mapstruct-processor is in annotationProcessorPaths

### Issue 2: Nested Mapper Not Injected
**Solution**: Add mapper to `uses` parameter: `@Mapper(uses = {OtherMapper.class})`

### Issue 3: Field Not Mapped
**Solution**: Add explicit @Mapping or check field names match exactly

### Issue 4: Circular Reference During Mapping
**Solution**: Exclude reverse relationship or use only ID fields

---

## Generated Code Example

MapStruct generates this from interface:

```java
// Interface
@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDTO toDTO(Address address);
}

// Generated Implementation
@Component
public class AddressMapperImpl implements AddressMapper {
    @Override
    public AddressDTO toDTO(Address address) {
        if (address == null) {
            return null;
        }
        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setId(address.getId());
        addressDTO.setStreet(address.getStreet());
        addressDTO.setCity(address.getCity());
        addressDTO.setState(address.getState());
        addressDTO.setCountry(address.getCountry());
        addressDTO.setZipCode(address.getZipCode());
        addressDTO.setLatitude(address.getLatitude());
        addressDTO.setLongitude(address.getLongitude());
        return addressDTO;
    }
}
```

**Key Points**:
- ✅ No reflection, just getter/setter calls
- ✅ Null-safe (checks for null)
- ✅ Type-safe (compile-time checks)
- ✅ High performance
- ✅ Automatically injected as Spring bean

---

## Comparison: Manual vs MapStruct

### Manual Mapper Implementation
```java
@Component
public class EntityMapperImpl {
    public UserDTO userToUserDTO(User user) {
        if (user == null) return null;
        
        UserDTO dto = new UserDTO();
        // 20+ lines of manual mapping
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        // ... tedious!
        
        return dto;
    }
}
```

### MapStruct Interface
```java
@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);
}
// That's it! Implementation generated at compile time!
```

---

## IDE Integration

### IntelliJ IDEA
- Supports MapStruct annotations
- Shows mapping relationships
- Detects unmapped properties

### Eclipse
- Full support via annotation processor
- Validates mappings

### VS Code
- Works via Maven/Gradle

---

## Performance Notes

MapStruct-generated mappers are **as fast as hand-written code** because they generate the same getter/setter calls:

```java
// MapStruct generates this (NOT reflection)
dto.setId(entity.getId());

// NOT this (reflection)
Field field = entity.getClass().getDeclaredField("id");
field.setAccessible(true);
Object value = field.get(entity);
```

**Benchmark Results** (typical):
- MapStruct: ~1μs per mapping
- Reflection-based: ~100-1000μs per mapping
- Manual code: ~1μs per mapping

---

## Testing MapStruct Mappers

```java
@SpringBootTest
public class UserMapperTest {
    
    @Autowired
    private UserMapper userMapper;
    
    @Test
    public void testUserToDTO() {
        User user = User.builder()
            .id(1L)
            .firstName("John")
            .email("john@example.com")
            .build();
        
        UserDTO dto = userMapper.toDTO(user);
        
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("John", dto.getFirstName());
        // Password should NOT be in DTO (ignored)
    }
}
```

---

## Migration from Manual Mappers

To migrate from `EntityMapperImpl` to MapStruct:

1. Create mapper interfaces with `@Mapper` annotation
2. Delete manual mapper implementation
3. Update controller dependencies (inject mapper interface)
4. Rebuild project (MapStruct generates implementations)
5. Update controller methods to use mapper

**No code changes needed in services or entities!**

---

## Resources

- **Official Documentation**: https://mapstruct.org/documentation/stable/reference/html/
- **GitHub**: https://github.com/mapstruct/mapstruct
- **Spring Integration**: https://mapstruct.org/documentation/stable/reference/html/#spring

---

**Created**: February 17, 2026  
**Version**: MapStruct 1.5.5.Final  
**Status**: Production Ready ✅

