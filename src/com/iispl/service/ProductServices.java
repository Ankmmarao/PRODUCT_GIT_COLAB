package com.iispl.service;

import com.iispl.entity.Product;
import java.util.List;

public interface ProductServices {
	void createProduct(Product product);

	List<Product> getAllProducts();

	Product getProduct(String productCode);

	void updateProduct(String productCode, String productName);

	void deleteProduct(String productCode);

	List<Product> displayActiveProduct();

    void searchProductDetailsByName(String productName);
}
