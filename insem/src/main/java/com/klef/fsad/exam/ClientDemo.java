package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert records using persistent objects
        Transport t1 = new Transport("Bus", new Date(), "Available", "Hyderabad", "Vijayawada");
        Transport t2 = new Transport("Train", new Date(), "Running", "Chennai", "Bangalore");

        session.save(t1);
        session.save(t2);

        tx.commit();

        System.out.println("Records Inserted Successfully");

        // HQL Query (without WHERE clause)
        String hql = "from Transport";

        Query<Transport> query = session.createQuery(hql, Transport.class);

        List<Transport> list = query.list();

        System.out.println("Transport Records:");

        for(Transport t : list)
        {
            System.out.println(
                    t.getId()+" "
                    +t.getName()+" "
                    +t.getDate()+" "
                    +t.getStatus()+" "
                    +t.getSource()+" "
                    +t.getDestination()
            );
        }

        session.close();
        sf.close();
    }
}