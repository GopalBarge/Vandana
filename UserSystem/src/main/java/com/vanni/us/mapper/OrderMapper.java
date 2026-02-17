package com.vanni.us.mapper;

import com.vanni.us.dto.OrderDTO;
import com.vanni.us.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct Mapper for Order entity and DTO conversion.
 * Spring component automatically generated at compile time.
 */
@Mapper(componentModel = "spring")
public interface OrderMapper {

    /**
     * Converts Order entity to OrderDTO.
     * Maps user.id to userId and constructs userName from user's firstName and lastName.
     */
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", expression = "java(order.getUser() != null ? order.getUser().getFirstName() + \" \" + order.getUser().getLastName() : null)")
    OrderDTO toDTO(Order order);

    /**
     * Converts OrderDTO to Order entity.
     * Note: User object must be set separately in service layer.
     */
    @Mapping(target = "user", ignore = true)
    Order toEntity(OrderDTO orderDTO);
}

