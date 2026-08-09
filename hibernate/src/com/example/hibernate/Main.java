package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate-config.xml")
                .addAnnotatedClass(Users.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        Users user = new Users(1,"marwan","marwanelmehy7@gmail.com","01018029107");

        session.beginTransaction();
        session.save(user);
        session.getTransaction().commit();
    }
}