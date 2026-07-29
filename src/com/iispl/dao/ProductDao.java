package com.iispl.dao;

import java.util.List;

import com.iispl.entity.Product;

public interface ProductDao {

    // Create a new product
    void createProduct(Product product);

    // Retrieve all products
    List<Product> getAllProducts();

    // Retrieve a product by product code
    Product getProduct(String productCode);

    // Update product name by product code
    void updateProduct(String productCode, String productName);

    // Delete a product by product code
    void deleteProduct(String productCode);

}