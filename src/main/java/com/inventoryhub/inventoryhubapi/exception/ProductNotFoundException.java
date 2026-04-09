package com.inventoryhub.inventoryhubapi.exception;

// Custom exception thrown when a product is not found in the database
public class ProductNotFoundException extends RuntimeException {

    // Accepts a message describing which product was not found
    public ProductNotFoundException(String message) {
        super(message);
    }

}
