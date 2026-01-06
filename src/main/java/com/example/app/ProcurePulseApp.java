package com.example.app;

import com.example.entity.*;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProcurePulseApp {

    public static void main(String[] args) {

        Session session = null;
        Transaction tx = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Department dept = new Department();
            dept.setName("IT Department");
            session.save(dept);

            Employee emp = new Employee();
            emp.setName("Ravi Kumar");
            emp.setDepartment(dept);
            session.save(emp);

            Vendor vendor = new Vendor();
            vendor.setVendorCode("VEN-002");
            vendor.setName("Global Supplies");
            vendor.setEmail("contact@global.com");
            vendor.setPhone("8888888888");
            vendor.setStatus("ACTIVE");
            vendor.setCreatedOn(LocalDate.now());
            session.save(vendor);

            Invoice invoice = new Invoice();
            invoice.setInvoiceNo("INV-1001");
            invoice.setAmount(50000.0);
            invoice.setInvoiceDate(LocalDate.now());
            invoice.setVendor(vendor);
            session.save(invoice);

            Payment payment = new Payment();
            payment.setAmount(50000.0);
            payment.setPaidOn(LocalDateTime.now());
            payment.setInvoice(invoice);
            session.save(payment);

            tx.commit();
            System.out.println("All records inserted successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            HibernateUtil.getSessionFactory().close();
        }
    }
}
