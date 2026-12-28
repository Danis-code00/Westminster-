package uk.ac.westminster.products_api.exception;

import java.time.LocalDateTime;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
