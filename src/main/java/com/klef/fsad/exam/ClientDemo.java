package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Four Wheeler");
        v.setStatus("Available");
        v.setDate(new Date());

        session.save(v);   // INSERT

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        Vehicle v1 = session.get(Vehicle.class,1);
        v1.setName("Updated Car");
        v1.setStatus("Sold");

        session.update(v1);   // UPDATE

        tx2.commit();

        session.close();
    }
}