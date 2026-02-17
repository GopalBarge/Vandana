package com.vanni.us.mapper;

import com.vanni.us.dto.RoleDTO;
import com.vanni.us.entity.Role;
import org.mapstruct.Mapper;

/**
 * MapStruct Mapper for Role entity and DTO conversion.
 * Spring component automatically generated at compile time.
 */
@Mapper(componentModel = "spring")
public interface RoleMapper {

    /**
     * Converts Role entity to RoleDTO.
     * Excludes users collection to prevent circular references.
     */
    RoleDTO toDTO(Role role);

    /**
     * Converts RoleDTO to Role entity.
     */
    Role toEntity(RoleDTO roleDTO);
}

