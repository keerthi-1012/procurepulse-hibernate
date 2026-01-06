package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Payment;
import com.example.util.HibernateUtil;

public class PaymentDao {

    public void save(Payment payment) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(payment);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
