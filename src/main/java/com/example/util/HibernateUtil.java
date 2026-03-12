package com.example.util;

import com.example.entity.Product;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        try {
            Configuration config = new Configuration();

            // load configuration file
            config.configure("hibernate.cfg.xml");

            // register entity class
            config.addAnnotatedClass(Product.class);

            factory = config.buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed.");
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}