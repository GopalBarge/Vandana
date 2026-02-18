package com.vanni.us.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for Order entity.
 * Exposes order information without full user details to prevent circular references.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Order information")
public class OrderDTO {

    @Schema(description = "Order ID", example = "1")
    private Long id;

    @Schema(description = "Order number", example = "ORD-001")
    private String orderNumber;

    @Schema(description = "Order amount", example = "1250.50")
    private Double amount;

    @Schema(description = "Order date and time", example = "2024-01-15T10:30:00")
    private LocalDateTime orderDate;

    @Schema(description = "Order status", example = "COMPLETED")
    private String status;

    @Schema(description = "User ID who placed the order", example = "1")
    private Long userId;

    @Schema(description = "User name", example = "John Doe")
    private String userName;
}

