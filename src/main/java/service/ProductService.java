package service;

import dao.ProductDAO;
import entity.Product;

public class ProductService {

    private ProductDAO dao = new ProductDAO();

    // CREATE
    public void addProduct(String name, String desc, double price, int qty) {

        if (price <= 0 || qty < 0) {
            System.out.println("Invalid product data!");
            return;
        }

        Product p = new Product(name, desc, price, qty);
        dao.addProduct(p);
        System.out.println("Product added successfully!");
    }

    // READ
    public void getProduct(int id) {
        Product p = dao.getProduct(id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Product not found!");
        }
    }

    // UPDATE
    public void updateProduct(int id, double price, int qty) {

        if (price <= 0 || qty < 0) {
            System.out.println("Invalid update values!");
            return;
        }

        dao.updateProduct(id, price, qty);
        System.out.println("Product updated!");
    }

    // DELETE
    public void deleteProduct(int id) {
        dao.deleteProduct(id);
        System.out.println("Product deleted!");
    }
}