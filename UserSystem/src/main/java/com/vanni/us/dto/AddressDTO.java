package com.vanni.us.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Data Transfer Object for Address entity.
 * Exposes only necessary address information without database-specific details.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Address information")
public class AddressDTO {

    @Schema(description = "Address ID", example = "1")
    private Long id;

    @Schema(description = "Street address", example = "123 Main Street")
    private String street;

    @Schema(description = "City", example = "New York")
    private String city;

    @Schema(description = "State code", example = "NY")
    private String state;

    @Schema(description = "Country", example = "USA")
    private String country;

    @Schema(description = "ZIP/Postal code", example = "10001")
    private String zipCode;

    @Schema(description = "Latitude coordinate", example = "40.7128")
    private Double latitude;

    @Schema(description = "Longitude coordinate", example = "-74.0060")
    private Double longitude;
}

