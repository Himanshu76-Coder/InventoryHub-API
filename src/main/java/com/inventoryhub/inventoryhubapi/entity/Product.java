package com.inventoryhub.inventoryhubapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Marks this class as a JPA entity mapped to the "products" table in the database
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // Primary key, auto-incremented by the database
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Product name, cannot be null in the database
    @Column(nullable = false)
    private String name;

    // Product description, stored as TEXT to allow longer content
    @Column(columnDefinition = "TEXT")
    private String description;

    // Product price, using BigDecimal for accurate decimal handling
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Number of units in stock
    @Column(nullable = false)
    private Integer quantity;

    // Category the product belongs to
    private String category;

    // Name of the product supplier
    @Column(name = "supplier_name")
    private String supplierName;

    // Product status: ACTIVE, INACTIVE, or OUT_OF_STOCK
    private String status;

    // Automatically set to current time when the product is first saved
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Automatically updated to current time whenever the product is modified
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
