package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Booking b = new Booking();
        b.setName("Satwik");
        b.setDate("2026-03-10");
        b.setStatus("Confirmed");

        session.persist(b);

        tx.commit();

        // View Records using HQL
        Query q = session.createQuery("from Booking");

        List<Booking> list = q.list();

        for(Booking bk : list)
        {
            System.out.println(bk.getId()+" "
            +bk.getName()+" "
            +bk.getDate()+" "
            +bk.getStatus());
        }

        session.close();
    }
}