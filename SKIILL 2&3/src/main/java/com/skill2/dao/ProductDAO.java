package com.skill2.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.skill2.entity.Product;
import com.skill2.util.HibernateUtil;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(product);

        tx.commit();
        session.close();

        System.out.println("Insertion successfully completed\n");
    }

    // READ BY ID
    public void getProductById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, id);

        if (product != null) {
            System.out.println("Product Retrieved by ID:");
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println();
        }

        session.close();
    }

    // UPDATE
    public void updateProduct(int id, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            product.setPrice(price);
            product.setQuantity(quantity);
            session.update(product);

            System.out.println("Updated product details:");
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println();
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            System.out.println("Product discontinued:");
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());

            session.delete(product);
            System.out.println("Product deleted successfully");
        }

        tx.commit();
        session.close();
    }
}
