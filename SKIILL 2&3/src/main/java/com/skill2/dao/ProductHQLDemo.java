package com.skill2.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.skill2.entity.Product;
import com.skill2.util.HibernateUtil;

public class ProductHQLDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("Products sorted by price (Ascending):");
        Query<Product> q1 = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
        List<Product> list1 = q1.list();
        for(Product p : list1){
            System.out.println(p.getId()+" "+p.getName()+" "+p.getPrice()+" "+p.getQuantity());
        }

        System.out.println("\nProducts sorted by price (Descending):");
        Query<Product> q2 = session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class);
        List<Product> list2 = q2.list();
        for(Product p : list2){
            System.out.println(p.getId()+" "+p.getName()+" "+p.getPrice()+" "+p.getQuantity());
        }

        System.out.println("\nProducts sorted by quantity (Highest first):");
        Query<Product> q3 = session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
        List<Product> list3 = q3.list();
        for(Product p : list3){
            System.out.println(p.getId()+" "+p.getName()+" "+p.getQuantity());
        }

        System.out.println("\nFirst 3 products (Pagination):");
        Query<Product> q4 = session.createQuery("FROM Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        List<Product> list4 = q4.list();
        for(Product p : list4){
            System.out.println(p.getId()+" "+p.getName());
        }

        System.out.println("\nNext 3 products (Pagination):");
        Query<Product> q5 = session.createQuery("FROM Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        List<Product> list5 = q5.list();
        for(Product p : list5){
            System.out.println(p.getId()+" "+p.getName());
        }

        Query<Long> q6 = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        Long total = q6.uniqueResult();
        System.out.println("\nTotal products: "+total);

        Query<Long> q7 = session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
        Long available = q7.uniqueResult();
        System.out.println("Products with quantity > 0: "+available);

        Query<Double> q8 = session.createQuery("SELECT MAX(p.price) FROM Product p", Double.class);
        Double maxPrice = q8.uniqueResult();
        System.out.println("Maximum price: "+maxPrice);

        Query<Double> q9 = session.createQuery("SELECT MIN(p.price) FROM Product p", Double.class);
        Double minPrice = q9.uniqueResult();
        System.out.println("Minimum price: "+minPrice);

        System.out.println("\nProducts with price between 100 and 1000:");
        Query<Product> q10 = session.createQuery("FROM Product p WHERE p.price BETWEEN 100 AND 1000", Product.class);
        List<Product> list6 = q10.list();
        for(Product p : list6){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        System.out.println("\nNames starting with 'L':");
        Query<Product> q11 = session.createQuery("FROM Product p WHERE p.name LIKE 'L%'", Product.class);
        List<Product> list7 = q11.list();
        for(Product p : list7){
            System.out.println(p.getName());
        }

        System.out.println("\nNames ending with 'e':");
        Query<Product> q12 = session.createQuery("FROM Product p WHERE p.name LIKE '%e'", Product.class);
        List<Product> list8 = q12.list();
        for(Product p : list8){
            System.out.println(p.getName());
        }

        System.out.println("\nNames containing 'ap':");
        Query<Product> q13 = session.createQuery("FROM Product p WHERE p.name LIKE '%ap%'", Product.class);
        List<Product> list9 = q13.list();
        for(Product p : list9){
            System.out.println(p.getName());
        }

        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}