package com.siddhu;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = null;
        Transaction tx = null;

        try {

            session = factory.openSession();
            tx = session.beginTransaction();

            // Insert products
            Product p1 = new Product("Laptop","Gaming",90000,5);
            Product p2 = new Product("Mouse","Accessory",800,20);
            Product p3 = new Product("Keyboard","Accessory",2000,15);
            Product p4 = new Product("Monitor","Display",15000,8);
            Product p5 = new Product("Headphones","Audio",3000,12);
            Product p6 = new Product("Speaker","Audio",4000,6);
            Product p7 = new Product("Webcam","Camera",2500,9);
            Product p8 = new Product("SSD","Storage",7000,11);

            session.save(p1);
            session.save(p2);
            session.save(p3);
            session.save(p4);
            session.save(p5);
            session.save(p6);
            session.save(p7);
            session.save(p8);

            tx.commit();
            session.close();

            System.out.println("Products inserted");

            session = factory.openSession();

            // Sorting Ascending
            System.out.println("\nSort by price ASC");
            List<Product> asc = session.createQuery(
                    "FROM Product ORDER BY price ASC", Product.class).list();

            for(Product p : asc){
                System.out.println(p.getName()+" "+p.getPrice());
            }

            // Sorting Descending
            System.out.println("\nSort by price DESC");

            List<Product> desc = session.createQuery(
                    "FROM Product ORDER BY price DESC", Product.class).list();

            for(Product p : desc){
                System.out.println(p.getName()+" "+p.getPrice());
            }

            // Sort by quantity
            System.out.println("\nSort by quantity DESC");

            List<Product> qty = session.createQuery(
                    "FROM Product ORDER BY quantity DESC", Product.class).list();

            for(Product p : qty){
                System.out.println(p.getName()+" "+p.getQuantity());
            }

            // Pagination first 3
            System.out.println("\nFirst 3 products");

            Query<Product> query1 = session.createQuery("FROM Product", Product.class);
            query1.setFirstResult(0);
            query1.setMaxResults(3);

            List<Product> page1 = query1.list();

            for(Product p : page1){
                System.out.println(p.getName());
            }

            // Next 3 products
            System.out.println("\nNext 3 products");

            Query<Product> query2 = session.createQuery("FROM Product", Product.class);
            query2.setFirstResult(3);
            query2.setMaxResults(3);

            List<Product> page2 = query2.list();

            for(Product p : page2){
                System.out.println(p.getName());
            }

            // Count total products
            Long count = session.createQuery(
                    "SELECT COUNT(*) FROM Product", Long.class).uniqueResult();

            System.out.println("\nTotal products: "+count);

            // Count quantity > 0
            Long count2 = session.createQuery(
                    "SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class).uniqueResult();

            System.out.println("Products with quantity >0: "+count2);

            // Group by description
            System.out.println("\nGroup by description");

            List<Object[]> group = session.createQuery(
                    "SELECT description, COUNT(*) FROM Product GROUP BY description").list();

            for(Object[] row : group){
                System.out.println(row[0]+" "+row[1]);
            }

            // Min and Max price
            Object[] minmax = (Object[]) session.createQuery(
                    "SELECT MIN(price), MAX(price) FROM Product").uniqueResult();

            System.out.println("\nMin price: "+minmax[0]);
            System.out.println("Max price: "+minmax[1]);

            // Price range filter
            System.out.println("\nProducts price between 2000 and 10000");

            List<Product> range = session.createQuery(
                    "FROM Product WHERE price BETWEEN 2000 AND 10000", Product.class).list();

            for(Product p : range){
                System.out.println(p.getName()+" "+p.getPrice());
            }

            // LIKE queries

            System.out.println("\nNames starting with M");

            List<Product> start = session.createQuery(
                    "FROM Product WHERE name LIKE 'M%'", Product.class).list();

            start.forEach(p -> System.out.println(p.getName()));

            System.out.println("\nNames ending with r");

            List<Product> end = session.createQuery(
                    "FROM Product WHERE name LIKE '%r'", Product.class).list();

            end.forEach(p -> System.out.println(p.getName()));

            System.out.println("\nNames containing 'ea'");

            List<Product> contain = session.createQuery(
                    "FROM Product WHERE name LIKE '%ea%'", Product.class).list();

            contain.forEach(p -> System.out.println(p.getName()));

            System.out.println("\nNames length = 5");

            List<Product> length = session.createQuery(
                    "FROM Product WHERE LENGTH(name)=5", Product.class).list();

            length.forEach(p -> System.out.println(p.getName()));

            session.close();

        }
        finally {
            factory.close();
        }

    }
}