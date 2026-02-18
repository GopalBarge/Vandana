package com.vanni.us.mapper;

import com.vanni.us.dto.UserDTO;
import com.vanni.us.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct Mapper for User entity and DTO conversion.
 * Spring component automatically generated at compile time.
 * Uses other mappers (AddressMapper, CompanyMapper, RoleMapper) via dependency injection.
 */
@Mapper(componentModel = "spring", uses = {AddressMapper.class, CompanyMapper.class, RoleMapper.class})
public interface UserMapper {

    /**
     * Converts User entity to UserDTO.
     * Includes related DTOs (address, company, roles).
     * Calculates order aggregations (orderCount, totalOrderAmount).
     */
    @Mapping(target = "orderCount", expression = "java(user.getOrders() != null ? (long) user.getOrders().size() : 0L)")
    @Mapping(target = "totalOrderAmount", expression = "java(calculateTotalOrderAmount(user.getOrders()))")
    //@Mapping(target = "company", ignore = true)
    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "companyWebsite", source = "company.website")
    UserDTO toDTO(User user);

    /**
     * Converts UserDTO to User entity.
     * Reverse mapping for create/update operations.
     */
    User toEntity(UserDTO userDTO);

    /**
     * Helper method to calculate total order amount.
     * Can be used by MapStruct expressions.
     */
    default Double calculateTotalOrderAmount(java.util.List<com.vanni.us.entity.Order> orders) {
        if (orders == null || orders.isEmpty()) {
            return 0.0;
        }
        return orders.stream()
                .mapToDouble(order -> order.getAmount() != null ? order.getAmount() : 0.0)
                .sum();
    }
}

