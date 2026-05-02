package com.klef.fsad.exam.client;

import com.klef.fsad.exam.entity.Supplier;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        Session session1 = sessionFactory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Supplier supplier = new Supplier();
        supplier.setId(102);
        supplier.setName("DEF Suppliers");
        supplier.setDescription("Supplier of paint components");
        supplier.setDate("02-05-2026");
        supplier.setStatus("Active");

        session1.save(supplier);
        tx1.commit();

        System.out.println("Supplier Inserted Successfully!");
        System.out.println(supplier);

        session1.close();

        Session session2 = sessionFactory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Supplier persistentSupplier = session2.get(Supplier.class, 101);

        if (persistentSupplier != null) {
            persistentSupplier.setName("XYZ Suppliers Updated");
            persistentSupplier.setStatus("Inactive");

            session2.update(persistentSupplier);
            tx2.commit();

            System.out.println("\nSupplier Updated Successfully!");
            System.out.println(persistentSupplier);
        } else {
            System.out.println("Supplier not found!");
            tx2.rollback();
        }

        session2.close();
        sessionFactory.close();
    }
}
