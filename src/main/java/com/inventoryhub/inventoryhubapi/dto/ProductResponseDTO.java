package com.inventoryhub.inventoryhubapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// DTO for outgoing product data sent back to the client
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private String category;
    private String supplierName;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
