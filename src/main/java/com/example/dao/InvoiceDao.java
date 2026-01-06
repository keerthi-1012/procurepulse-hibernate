package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Invoice;
import com.example.util.HibernateUtil;

public class InvoiceDao {

    public void save(Invoice invoice) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(invoice);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
