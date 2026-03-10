package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class App 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Transport t1 = new Transport("Bus", new Date(), "Available", "Hyderabad", "Vijayawada");
        session.save(t1);

        tx.commit();

        String hql = "from Transport";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        List<Transport> list = query.list();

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