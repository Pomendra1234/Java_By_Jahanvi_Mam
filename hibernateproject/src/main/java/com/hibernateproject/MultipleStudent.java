package com.hibernateproject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;

public class MultipleStudent {
    public static void main(String[] args) {
         
        Session session = null;
        Transaction ts = null;
        // List<Student>=null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            ts = session.beginTransaction();

            // createQuery method of session.
            // List<Student> s = session.createQuery("FROM Student",Student.class).getResultList();  //Student is a entity not Table.


            // findMultiple method to retrieve those records on basis of primary key id.
            // List<Integer> list=Arrays.asList(1,2);
            // List<Student> s=session.findMultiple(Student.class,list);//session.findMultiple() केवल प्राइमरी की (Primary Key) के आधार पर ही डेटा खोजता है,
            
            // where 
            List<Student> s= session.createQuery("from Student s where s.fees>:amount",Student.class).setParameter("amount", 2500000).getResultList();


            if (s.isEmpty()) {
                System.out.println("There are no records available");
                return;
            }
            if(s!=null){
                 s.forEach((e)->{
                System.out.println(e);
            });
            }else{
                System.out.println("Empty");
            }
            ts.commit();
            System.out.println("Multiple Student Read Successfully.");

        } catch (Exception e) {
            if (ts != null) {
                ts.rollback();
                System.out.println("rollback done");
            }
            System.out.println(e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
            HibernateUtil.shutdown();
            System.out.println("Finally run");
        }
    }
}
