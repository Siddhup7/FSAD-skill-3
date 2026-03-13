package com.siddhu;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

public static void main(String[] args) {

SessionFactory factory = new Configuration()
.configure("hibernate.cfg.xml")
.addAnnotatedClass(Product.class)
.buildSessionFactory();

Session session = null;
Transaction tx = null;

try {

// INSERT
session = factory.openSession();
tx = session.beginTransaction();

Product p1 = new Product("Laptop","Gaming Laptop",90000,5);
Product p2 = new Product("Mouse","Wireless Mouse",800,20);

session.save(p1);
session.save(p2);

tx.commit();
session.close();

System.out.println("Products inserted successfully");

// READ
session = factory.openSession();

Product product = session.get(Product.class,1);

if(product!=null){
System.out.println("Product Name: "+product.getName());
System.out.println("Price: "+product.getPrice());
}

session.close();

// UPDATE
session = factory.openSession();
tx = session.beginTransaction();

Product updateProduct = session.get(Product.class,1);
updateProduct.setPrice(95000);

tx.commit();
session.close();

System.out.println("Product updated successfully");

// DELETE
session = factory.openSession();
tx = session.beginTransaction();

Product deleteProduct = session.get(Product.class,2);

if(deleteProduct!=null){
session.delete(deleteProduct);
}

tx.commit();
session.close();

System.out.println("Product deleted successfully");

}

finally{
factory.close();
}

}
}