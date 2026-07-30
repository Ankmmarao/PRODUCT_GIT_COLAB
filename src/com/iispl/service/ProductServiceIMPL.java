package com.iispl.service;

import com.iispl.dao.ProductDao;
import com.iispl.dao.ProductDaoIMPL;
import com.iispl.entity.Product;
import java.util.List;

public class ProductServiceIMPL implements ProductServices {

    private ProductDao productDao = new ProductDaoIMPL();

    @Override
    public void createProduct(Product product) {

        productDao.createProduct(product);

    }

    @Override
    public List<Product> getAllProducts() {

        return productDao.getAllProducts();

    }

    @Override
    public Product getProduct(String productCode) {

        return productDao.getProduct(productCode);

    }

    @Override
    public void updateProduct(String productCode, String productName) {

        productDao.updateProduct(productCode, productName);

    }

    @Override
    public void deleteProduct(String productCode) {

        productDao.deleteProduct(productCode);

    }
     @Override
    public List<Product> displayActiveProduct() {

        return productDao.displayActiveProduct();

    }

     @Override
     public void searchProductDetailsByName(String productName) {
        productDao.searchProductDetailsByName( productName);

     }

}