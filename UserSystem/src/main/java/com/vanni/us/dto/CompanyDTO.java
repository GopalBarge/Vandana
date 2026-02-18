package com.vanni.us.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Data Transfer Object for Company entity.
 * Exposes company information without user collections to prevent circular references.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Company information")
public class CompanyDTO {

    @Schema(description = "Company ID", example = "1")
    private Long id;

    @Schema(description = "Company name", example = "Tech Innovations Inc")
    private String name;

    @Schema(description = "Industry type", example = "Technology")
    private String industry;

    @Schema(description = "Company registration number", example = "TII-2021-001")
    private String registrationNumber;

    @Schema(description = "Company website", example = "https://techinnovations.com")
    private String website;

    @Schema(description = "Number of employees", example = "150")
    private Integer employeeCount;
}

