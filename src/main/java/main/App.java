package main;

import service.ProductService;

public class App {
    public static void main(String[] args) {

        ProductService service = new ProductService();

        // Insert
        service.addProduct("Laptop", "Dell", 50000, 10);
        service.addProduct("Phone", "Samsung", 20000, 20);

        // Read
        service.getProduct(1);

        // Update
        service.updateProduct(1, 55000, 8);

        // Delete
        service.deleteProduct(2);
    }
}