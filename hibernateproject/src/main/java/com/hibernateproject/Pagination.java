package com.hibernateproject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;

public class Pagination {
    public static void main(String[] args) {
        Session session=null;
        Transaction transaction=null;
        
        try {
            session=HibernateUtil.getSessionFactory().openSession();
            transaction=session.beginTransaction();

            List<Student> list=session.createQuery("from Student",Student.class).setFirstResult(2).setMaxResults(3).getResultList();
            for(Student s :list){
                System.out.println(s);
            }
            transaction.commit();
            System.out.println("Student Read Successfully.");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        } finally {
            if (session != null) {
                session.close();
            }
            HibernateUtil.shutdown();
        }
    }
}
