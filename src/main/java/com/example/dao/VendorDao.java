package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Vendor;
import com.example.util.HibernateUtil;

public class VendorDao {

    public void save(Vendor vendor) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(vendor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
