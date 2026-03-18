package Service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import Entity.Product;

public class App {
    public static void main(String[] args) {
        // 1. Initialize Hibernate SessionFactory
        SessionFactory factory = new Configuration()
                                    .configure("hibernate.cfg.xml")
                                    .addAnnotatedClass(Product.class)
                                    .buildSessionFactory();
        
        // 2. Open a Session
        Session session = factory.openSession();
        
        try {
            // --- CREATE (Insert a Product) ---
            Transaction t1 = session.beginTransaction();
            Product newProduct = new Product();
            newProduct.setName("Laptop");
            newProduct.setDescription("Gaming Laptop");
            newProduct.setPrice(72000.0);
            newProduct.setQuantity(8);
            
            session.save(newProduct);
            t1.commit();
            System.out.println("Product saved successfully!");

            // --- READ (Retrieve by ID) ---
            int productId = newProduct.getId(); 
            Product retrieved = session.get(Product.class, productId);
            System.out.println("Retrieved Product: " + retrieved.getName());

            // --- UPDATE (Change Price) ---
            Transaction t2 = session.beginTransaction();
            retrieved.setPrice(75000.0);
            session.update(retrieved);
            t2.commit();
            System.out.println("Product updated successfully!");

            // --- DELETE (Remove Product) ---
            /* Transaction t3 = session.beginTransaction();
            session.delete(retrieved);
            t3.commit();
            System.out.println("Product deleted successfully!");
            */

        } finally {
            session.close();
            factory.close();
        }
    }
}