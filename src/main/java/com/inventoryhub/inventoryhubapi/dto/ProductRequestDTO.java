package com.inventoryhub.inventoryhubapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// DTO for incoming product data from the client (used in POST and PUT requests)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO {

    // Product name is required
    @NotBlank(message = "Product name must not be blank")
    private String name;

    // Description is optional, no validation needed
    private String description;

    // Price is required and must be a positive number
    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be a positive number")
    private BigDecimal price;

    // Quantity is required and cannot be negative
    @NotNull(message = "Quantity must not be null")
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantity;

    // Category is optional
    private String category;

    // Supplier name is optional
    private String supplierName;

    // Status is required (ACTIVE, INACTIVE, OUT_OF_STOCK)
    @NotBlank(message = "Status must not be blank")
    private String status;

}
