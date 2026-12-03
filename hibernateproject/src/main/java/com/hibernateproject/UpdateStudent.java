package com.hibernateproject;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;

public class UpdateStudent {
    public static void main(String[] args) {
        Session session = null;
        Transaction ts = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            ts = session.beginTransaction();
            Student s = session.find(Student.class, 1);
            s.setFees(40000d);
            session.merge(s);
            ts.commit();
            System.out.println("Student Record Updated Successfully.");

        } catch (Exception e) {
            if (ts != null) {
                ts.rollback();
            }
        } finally {
            if (session != null) {
                session.close();
            }
            HibernateUtil.shutdown();
        }
    }
}
