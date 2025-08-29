package com.example.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Developer d1 = new Developer();

        // Adding data to the database

        d1.setName("Praju");
        d1.setTech("AI");

        Configuration config = new Configuration();

        config.addAnnotatedClass(com.example.hibernatedemo.Developer.class);

        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(d1);

        // Creating another row for the table

        Developer d2 = new Developer();

        d2.setName("Harsh");
        // d2.setTech("Spring");
        d2.setTech("SEO");

        session.persist(d2);

        // Updating the data in the table

        session.merge(d2);

        transaction.commit();

        // Fetching data from the table

        Developer finding_dev = session.get(Developer.class, 2);

        System.out.println("Fetching the data from the table - ");
        System.out.println(finding_dev);

        session.close();

        factory.close();

    }
}
