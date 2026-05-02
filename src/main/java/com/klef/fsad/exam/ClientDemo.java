package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Department d = new Department();
        d.setName("ECE");
        d.setDescription("Computer Science enginerring");
        d.setDate(new Date());
        d.setStatus("Active");

        session.save(d);

        session.getTransaction().commit();
        System.out.println("Inserted ID: " + d.getId());

        // UPDATE (change only one value)
        session.beginTransaction();

        Department upd = session.get(Department.class, d.getId());

        if(upd != null)
        {
            upd.setStatus("Inactive");   // 👈 change only THIS

            session.update(upd);
            System.out.println("Updated Successfully");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}