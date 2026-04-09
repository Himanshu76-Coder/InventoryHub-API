package com.inventoryhub.inventoryhubapi.service;

import com.inventoryhub.inventoryhubapi.dto.ProductRequestDTO;
import com.inventoryhub.inventoryhubapi.dto.ProductResponseDTO;

import java.util.List;

// Service interface that defines all product-related business operations
public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO requestDTO);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO);

    void deleteProduct(Long id);

    List<ProductResponseDTO> searchProductsByName(String name);

    List<ProductResponseDTO> getProductsByCategory(String category);

    List<ProductResponseDTO> getProductsByStatus(String status);

}
