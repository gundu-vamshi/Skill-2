package com.skill2.main;

import com.skill2.dao.ProductDAO;
import com.skill2.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        dao.saveProduct(new Product("Laptop", "HP Laptop", 72000, 8));
        dao.saveProduct(new Product("Mobile", "Samsung", 25000, 12));
        dao.saveProduct(new Product("Earphones", "Boat", 150, 300));

        dao.getProductById(12);
        dao.updateProduct(14, 150, 300);
        dao.deleteProduct(13);
    }
}
