package com.inventoryhub.inventoryhubapi.service;

import com.inventoryhub.inventoryhubapi.dto.ProductRequestDTO;
import com.inventoryhub.inventoryhubapi.dto.ProductResponseDTO;
import com.inventoryhub.inventoryhubapi.entity.Product;
import com.inventoryhub.inventoryhubapi.exception.ProductNotFoundException;
import com.inventoryhub.inventoryhubapi.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// Service implementation that contains all the business logic for product operations
@Service
public class ProductServiceImpl implements ProductService {

    // Repository is injected through the constructor (constructor injection)
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Creates a new product and saves it to the database
    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = mapToEntity(requestDTO);
        Product savedProduct = productRepository.save(product);
        return mapToResponseDTO(savedProduct);
    }

    // Returns a list of all products in the database
    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductResponseDTO> responseList = new ArrayList<>();

        for (Product product : products) {
            responseList.add(mapToResponseDTO(product));
        }

        return responseList;
    }

    // Finds a single product by ID, throws exception if not found
    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        return mapToResponseDTO(product);
    }

    // Updates an existing product's fields and saves the changes
    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));

        // Update each field with the new values from the request
        existingProduct.setName(requestDTO.getName());
        existingProduct.setDescription(requestDTO.getDescription());
        existingProduct.setPrice(requestDTO.getPrice());
        existingProduct.setQuantity(requestDTO.getQuantity());
        existingProduct.setCategory(requestDTO.getCategory());
        existingProduct.setSupplierName(requestDTO.getSupplierName());
        existingProduct.setStatus(requestDTO.getStatus());

        Product updatedProduct = productRepository.save(existingProduct);
        return mapToResponseDTO(updatedProduct);
    }

    // Deletes a product by ID, throws exception if not found
    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        productRepository.delete(product);
    }

    // Returns products whose name contains the search keyword
    @Override
    public List<ProductResponseDTO> searchProductsByName(String name) {
        List<Product> products = productRepository.findByNameContainingIgnoreCase(name);
        List<ProductResponseDTO> responseList = new ArrayList<>();

        for (Product product : products) {
            responseList.add(mapToResponseDTO(product));
        }

        return responseList;
    }

    // Returns all products that belong to the given category
    @Override
    public List<ProductResponseDTO> getProductsByCategory(String category) {
        List<Product> products = productRepository.findByCategory(category);
        List<ProductResponseDTO> responseList = new ArrayList<>();

        for (Product product : products) {
            responseList.add(mapToResponseDTO(product));
        }

        return responseList;
    }

    // Returns all products that have the given status
    @Override
    public List<ProductResponseDTO> getProductsByStatus(String status) {
        List<Product> products = productRepository.findByStatus(status);
        List<ProductResponseDTO> responseList = new ArrayList<>();

        for (Product product : products) {
            responseList.add(mapToResponseDTO(product));
        }

        return responseList;
    }

    // Maps ProductRequestDTO fields to a Product entity object
    private Product mapToEntity(ProductRequestDTO requestDTO) {
        Product product = new Product();
        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setQuantity(requestDTO.getQuantity());
        product.setCategory(requestDTO.getCategory());
        product.setSupplierName(requestDTO.getSupplierName());
        product.setStatus(requestDTO.getStatus());
        return product;
    }

    // Maps a Product entity object to a ProductResponseDTO
    private ProductResponseDTO mapToResponseDTO(Product product) {
        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(product.getId());
        responseDTO.setName(product.getName());
        responseDTO.setDescription(product.getDescription());
        responseDTO.setPrice(product.getPrice());
        responseDTO.setQuantity(product.getQuantity());
        responseDTO.setCategory(product.getCategory());
        responseDTO.setSupplierName(product.getSupplierName());
        responseDTO.setStatus(product.getStatus());
        responseDTO.setCreatedAt(product.getCreatedAt());
        responseDTO.setUpdatedAt(product.getUpdatedAt());
        return responseDTO;
    }

}
