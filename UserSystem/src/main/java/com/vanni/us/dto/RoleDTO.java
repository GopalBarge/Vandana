package com.vanni.us.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Data Transfer Object for Role entity.
 * Exposes role information without user collections to prevent circular references.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Role information")
public class RoleDTO {

    @Schema(description = "Role ID", example = "1")
    private Long id;

    @Schema(description = "Role name", example = "ADMIN")
    private String name;

    @Schema(description = "Role description", example = "Administrator with full access")
    private String description;
}

