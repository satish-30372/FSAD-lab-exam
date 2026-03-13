package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery();
        d.setName("Laptop Delivery");
        d.setDate(new Date());
        d.setStatus("Shipped");
        d.setAddress("Hyderabad");
        d.setCost(500.0);

        session.save(d);

        System.out.println("Record Inserted Successfully");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        String hql = "delete from Delivery where id=?1";

        Query query = session.createQuery(hql);
        query.setParameter(1, 1); 

        int result = query.executeUpdate();

        System.out.println(result + " Record Deleted");

        tx2.commit();

        session.close();
        sf.close();
    }
}
