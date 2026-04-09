package com.inventoryhub.inventoryhubapi.repository;

import com.inventoryhub.inventoryhubapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repository interface for Product — JPA provides all basic CRUD operations automatically
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find products whose name contains the keyword (case-insensitive search)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find all products that belong to a specific category
    List<Product> findByCategory(String category);

    // Find all products that have a specific status (ACTIVE, INACTIVE, OUT_OF_STOCK)
    List<Product> findByStatus(String status);

}
