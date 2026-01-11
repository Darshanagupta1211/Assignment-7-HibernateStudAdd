package com.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Create Address
        Address addr1 = new Address("Mumbai", "Maharashtra", "400001");
        Address addr2 = new Address("Pune", "Maharashtra", "411001");

        session.save(addr1);
        session.save(addr2);

        // Create Student
        Student s1 = new Student("Darshana", "darshana@gmail.com", 21, "CSE", addr1);
        Student s2 = new Student("Bhavesh", "bhavesh@gmail.com", 22, "IT", addr2);

        session.save(s1);
        session.save(s2);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Student and Address saved successfully");
    }
}
