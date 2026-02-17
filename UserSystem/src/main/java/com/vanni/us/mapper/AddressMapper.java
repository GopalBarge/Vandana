package com.vanni.us.mapper;

import com.vanni.us.dto.AddressDTO;
import com.vanni.us.entity.Address;
import org.mapstruct.Mapper;

/**
 * MapStruct Mapper for Address entity and DTO conversion.
 * Spring component automatically generated at compile time.
 * Mapper = @Mapper(componentModel = "spring") → @Component bean
 */
@Mapper(componentModel = "spring")
public interface AddressMapper {

    /**
     * Converts Address entity to AddressDTO.
     */
    AddressDTO toDTO(Address address);

    /**
     * Converts AddressDTO to Address entity.
     */
    Address toEntity(AddressDTO addressDTO);
}

