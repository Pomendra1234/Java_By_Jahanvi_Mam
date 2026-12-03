package com.hibernateproject;

import org.hibernate.Session;

import com.hibernateproject.util.HibernateUtil;
import org.hibernate.Transaction;

public class DeleteStudent {
    public static void main(String[] args) {
        Session session=null;
        Transaction ts=null;
        try {
            session=HibernateUtil.getSessionFactory().openSession();
            ts=session.beginTransaction();
            Student s=session.find(Student.class,4);
            System.out.println(s);
            if(s!=null){
                session.remove(s);
            }
            ts.commit();
            System.out.println("Student Record Deleted Successfully.");

        } catch (Exception e) {
            if(ts!=null){
                ts.rollback();
            }
        }finally{
            if(session!=null){
                session.close();
            }
            HibernateUtil.shutdown();
        }
    }   
}
