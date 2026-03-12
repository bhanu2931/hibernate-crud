package com.example;

import com.example.dao.ProductDAO;
import com.example.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // CREATE
        Product p1 = new Product("Laptop", "Hyderabad");
        dao.saveProduct(p1);
        System.out.println("Product saved with ID: " + p1.getId());

        // READ
        Product fetched = dao.getProduct(p1.getId());
        System.out.println("Fetched Product: "
                + fetched.getId() + " "
                + fetched.getName() + " "
                + fetched.getCity());

        // UPDATE
        fetched.setCity("Vijayawada");
        dao.updateProduct(fetched);
        System.out.println("Product updated");

        // READ ALL
        System.out.println("All products in database:");
        dao.getAllProducts().forEach(p ->
                System.out.println(
                        p.getId() + " | " +
                        p.getName() + " | " +
                        p.getCity()
                )
        );

     // DELETE
     // dao.deleteProduct(p1.getId());
     // System.out.println("Product deleted");
        
        System.out.println("Program completed successfully!");
    }
}