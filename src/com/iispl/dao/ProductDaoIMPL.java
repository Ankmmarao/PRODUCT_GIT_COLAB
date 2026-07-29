package com.iispl.dao;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.entity.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

public class ProductDaoIMPL implements ProductDao {

    @Override
    public void createProduct(Product product) {

        String insertQuery = "INSERT INTO \"Product\" "
                + "(productcode, productName, productdescription, activationDate, expiryDate) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, product.getProductCode());
                preparedStatement.setString(2, product.getProductName());
                preparedStatement.setString(3, product.getProductDescription());
                preparedStatement.setObject(4, product.getActivationDate());
                preparedStatement.setObject(5, product.getExpiryDate());

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product Created Successfully.");
                } else {
                    System.out.println("Failed to Create Product.");
                }

            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public List<Product> getAllProducts() {

        List<Product> productList = new ArrayList<>();

        String selectQuery = "SELECT * FROM \"Product\"";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(selectQuery);
                    ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    Product product = new Product(
                            resultSet.getString("productcode"),
                            resultSet.getString("productName"),
                            resultSet.getString("productdescription"),
                            resultSet.getDate("activationDate").toLocalDate(),
                            resultSet.getDate("expiryDate").toLocalDate());

                    productList.add(product);
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return productList;
    }

    @Override
    public Product getProduct(String productCode) {

        Product product = null;

        String selectQuery = "SELECT * FROM \"Product\" WHERE productcode = ?";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(selectQuery)) {

                preparedStatement.setString(1, productCode);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    if (resultSet.next()) {

                        product = new Product(
                                resultSet.getString("productcode"),
                                resultSet.getString("productName"),
                                resultSet.getString("productdescription"),
                                resultSet.getDate("activationDate").toLocalDate(),
                                resultSet.getDate("expiryDate").toLocalDate());

                    } else {
                        System.out.println("Product Not Found.");
                    }
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return product;
    }

    @Override
    public void updateProduct(String productCode, String productName) {

        String updateQuery = "UPDATE \"Product\" SET productName = ? WHERE productcode = ?";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {

                preparedStatement.setString(1, productName);
                preparedStatement.setString(2, productCode);

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product Updated Successfully.");
                } else {
                    System.out.println("Product Not Found.");
                }

            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(String productCode) {

        String deleteQuery = "DELETE FROM \"Product\" WHERE productcode = ?";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery)) {

                preparedStatement.setString(1, productCode);

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product Deleted Successfully.");
                } else {
                    System.out.println("Product Not Found.");
                }

            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
@Override
    public List<Product> displayActiveProduct() {

        List<Product> activeProducts = new ArrayList<>();

        String selectQuery = "SELECT * FROM \"Product\" WHERE activationDate <= CURRENT_DATE AND expiryDate >= CURRENT_DATE";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(selectQuery);
                    ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    Product product = new Product(
                            resultSet.getString("productcode"),
                            resultSet.getString("productName"),
                            resultSet.getString("productdescription"),
                            resultSet.getDate("activationDate").toLocalDate(),
                            resultSet.getDate("expiryDate").toLocalDate());

                    activeProducts.add(product);
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return activeProducts;
    }

    @Override
    public List<Product> getExpireProducts() {
        List<Product> productList = new ArrayList<>();

        String expireQuery = "SELECT * FROM products WHERE expiry_date < CURRENT_DATE;";

        try {

            DataSource dataSource = ConnectionPool.getDataSource();

            try (Connection connection = dataSource.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(expireQuery);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    Product product = new Product(
                            resultSet.getString("productcode"),
                            resultSet.getString("productName"),
                            resultSet.getString("productdescription"),
                            resultSet.getDate("activationDate").toLocalDate(),
                            resultSet.getDate("expiryDate").toLocalDate());

                    productList.add(product);
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return productList;
    }

}