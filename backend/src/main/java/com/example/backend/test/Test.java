package com.example.backend.test;

import com.example.backend.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();
        System.out.println(configuration);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        User user = new User();
        user.setEmail("111");
        user.setPassword("111");
        session.save(user);
        session.beginTransaction().commit();
        session.close();

    }
}
