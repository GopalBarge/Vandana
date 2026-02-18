package com.vanni.us.dto;

import com.vanni.us.constants.Gender;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.List;

/**
 * Data Transfer Object for User entity.
 * Exposes only necessary user information without sensitive data or nested collections.
 * Primary DTO for API responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "User information")
public class UserDTO {

    @Schema(description = "User ID", example = "1")
    private Long id;

    @Schema(description = "First name", example = "John")
    private String firstName;

    @Schema(description = "Last name", example = "Doe")
    private String lastName;

    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Age", example = "32")
    private Integer age;

    @Schema(description = "Active status", example = "true")
    private Boolean active;

    @Schema(description = "Gender", example = "MALE")
    private Gender gender;

    @Schema(description = "Account creation timestamp", example = "2024-01-15T10:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "User address details")
    private AddressDTO address;

    @Schema(description = "User company details")
    private CompanyDTO company;
    @Schema(description = "User company name")
    private String companyName;
    @Schema(description = "User company website")
    private String companyWebsite;

    @Schema(description = "User roles", example = "[\"ADMIN\", \"USER\"]")
    private Set<RoleDTO> roles;

    @Schema(description = "User phone numbers", example = "[\"+1-555-0101\", \"+1-555-0102\"]")
    private Set<String> phoneNumbers;

    @Schema(description = "Number of orders placed", example = "5")
    private Long orderCount;

    @Schema(description = "Total amount spent on orders", example = "1250.50")
    private Double totalOrderAmount;
}

