package com.hibernateproject;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;

public class ReadStudent {
    public static void main(String[] args) {
         
        Session session = null;
        Transaction ts = null;
        // List<Student>=null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            ts = session.beginTransaction();
            Student s = session.find(Student.class, 4);
            // Dirty checking;
            System.out.println("old fees "+s.getName());
            s.setName("Santi Devi");
            System.out.println("New Name : "+s.getName());
            if(s!=null){
                System.out.println(s);
            }
            ts.commit();
            System.out.println("Student Read Successfully.");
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

