
package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Emp.class)
                .buildSessionFactory();

        // Open Session
        Session session = factory.openSession();

        try {

            // Begin Transaction
            session.beginTransaction();

            // Create new employee object
            Emp emp = new Emp("Khushabu", 30000);

            // Save employee object
            session.persist(emp);

            // Commit Transaction
            session.getTransaction().commit();

            System.out.println("Employee saved successfully!");

        }
        catch (Exception e) {

            e.printStackTrace();

        }
        finally {

            session.close();
            factory.close();

        }
    }
}
