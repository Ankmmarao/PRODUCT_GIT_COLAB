package com.iispl.dao;

import com.iispl.entity.Product;
import java.util.List;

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

    // Retrieve all active products
    List<Product> displayActiveProduct();

    //Retrieve a product details by its name
    void searchProductDetailsByName(String productName);

}