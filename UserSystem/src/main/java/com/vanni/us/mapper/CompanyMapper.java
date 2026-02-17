package com.vanni.us.mapper;

import com.vanni.us.dto.CompanyDTO;
import com.vanni.us.entity.Company;
import org.mapstruct.Mapper;

/**
 * MapStruct Mapper for Company entity and DTO conversion.
 * Spring component automatically generated at compile time.
 */
@Mapper(componentModel = "spring")
public interface CompanyMapper {

    /**
     * Converts Company entity to CompanyDTO.
     * Excludes users collection to prevent circular references.
     */
    CompanyDTO toDTO(Company company);

    /**
     * Converts CompanyDTO to Company entity.
     */
    Company toEntity(CompanyDTO companyDTO);
}

