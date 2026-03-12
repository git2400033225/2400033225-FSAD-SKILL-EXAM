package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        Inventory i = new Inventory();

        i.setName("Laptop");
        i.setDescription("Dell Laptop");
        i.setDate("12-03-2026");
        i.setStatus("Available");

        session.save(i);

        session.getTransaction().commit();

        System.out.println("Record Inserted");

        session.beginTransaction();

        Inventory obj = session.get(Inventory.class,1);

        if(obj != null)
        {
            session.delete(obj);
            System.out.println("Record Deleted");
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}