package com.iispl.service;

import java.util.List;

import com.iispl.entity.Product;

public interface ProductServices {
	void createProduct(Product product);

	List<Product> getAllProducts();

	Product getProduct(String productCode);

	void updateProduct(String productCode, String productName);

	void deleteProduct(String productCode);
}
