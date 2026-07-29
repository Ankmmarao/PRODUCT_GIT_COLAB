package com.iispl.main;

import com.iispl.entity.Product;
import com.iispl.service.ProductServiceIMPL;
import com.iispl.service.ProductServices;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ProductUtility {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductServices productService = new ProductServiceIMPL();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== PRODUCT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Create Product");
            System.out.println("2. View All Products");
            System.out.println("3. View Product By Code");
            System.out.println("4. Update Product Name");
            System.out.println("5. Delete Product");
            System.out.println("8. Display Expire Products");
            System.out.println("9. Display Activate Products");
            System.out.println("10. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    createProduct();
                    break;

                case 2:
                    displayAllProducts();
                    break;

                case 3:
                    viewProductByCode();
                    break;

                case 4:
                    updateProductName();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 8:
                    displayExpireProducts();

                case 9:
                    displayActivateProducts();
                    break;

                case 10:
                    System.out.println("Thank You... Application Closed.");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice. Please Try Again.");
            }
        }
    }


    // Create Product
    private static void createProduct() {

        System.out.print("Enter Product Code : ");
        String productCode = scanner.next();

        System.out.print("Enter Product Name : ");
        String productName = scanner.next();
        scanner.nextLine();

        System.out.print("Enter Product Description : ");
        String description = scanner.nextLine();

        System.out.print("Enter Activation Date (yyyy-MM-dd) : ");
        LocalDate activationDate = LocalDate.parse(scanner.next());

        System.out.print("Enter Expiry Date (yyyy-MM-dd) : ");
        LocalDate expiryDate = LocalDate.parse(scanner.next());

        Product product = new Product(
                productCode,
                productName,
                description,
                activationDate,
                expiryDate);

        productService.createProduct(product);
    }

    // View All Products
    private static void displayAllProducts() {

        List<Product> products = productService.getAllProducts();

        if (products == null || products.isEmpty()) {
            System.out.println("No Products Found.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    // View Product By Code
    private static void viewProductByCode() {

        System.out.print("Enter Product Code : ");
        String productCode = scanner.next();

        Product product = productService.getProduct(productCode);

        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product Not Found.");
        }
    }

    // Update Product Name
    private static void updateProductName() {

        System.out.print("Enter Product Code : ");
        String productCode = scanner.next();

        System.out.print("Enter New Product Name : ");
        String productName = scanner.next();

        productService.updateProduct(productCode, productName);
    }

    // Delete Product
    private static void deleteProduct() {

        System.out.print("Enter Product Code : ");
        String productCode = scanner.next();

        productService.deleteProduct(productCode);
    }

    // Display Active Products
    private static void displayActivateProducts() {

        List<Product> activeProducts = productService.displayActiveProduct();

        if (activeProducts == null || activeProducts.isEmpty()) {
            System.out.println("No Active Products Found.");
            return;
        }

        System.out.printf("%-15s %-20s %-30s %-15s %-15s%n",
                "Product Code", "Product Name", "Description", "Activation", "Expiry");
        System.out.println("-".repeat(95));

        for (Product product : activeProducts) {
            System.out.printf("%-15s %-20s %-30s %-15s %-15s%n",
                    product.getProductCode(),
                    product.getProductName(),
                    product.getProductDescription(),
                    product.getActivationDate(),
                    product.getExpiryDate());
        }

        }


        //Display Expire products
        private static void displayExpireProducts() {
            List<Product> products = productService.getExpireProducts();

            if (products == null || products.isEmpty()) {
                System.out.println("No Products Found.");
                return;
            }

            for (Product product : products) {
                System.out.println(product);
            }
        }



}