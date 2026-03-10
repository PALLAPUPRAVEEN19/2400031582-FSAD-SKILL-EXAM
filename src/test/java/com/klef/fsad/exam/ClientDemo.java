package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment();
        s.setName("Laptop");
        s.setDate("2026-03-10");
        s.setStatus("Shipped");

        session.persist(s);

        tx.commit();
        session.close();

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Query q = session2.createQuery("delete from Shipment where id=:sid");
        q.setParameter("sid",1);
        q.executeUpdate();

        tx2.commit();
        session2.close();

        System.out.println("Operation Completed");
    }
}