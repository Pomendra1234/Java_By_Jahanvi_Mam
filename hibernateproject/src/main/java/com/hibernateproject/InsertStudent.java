package com.hibernateproject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;


// import ;
public class InsertStudent {
    public static void main(String[] args) {
        Session session = null;
        Transaction tx=null;

        try {
            session=HibernateUtil.getSessionFactory().openSession();  //to connect with database 
            tx=session.beginTransaction();    //group all operation in one unit
            boolean t=true;
            Scanner sc=new Scanner(System.in);
            while (t) { 
                sc.nextLine();
              Student s=new Student();
              System.out.println("Enter the name");
                s.setName(sc.nextLine());
                sc.nextLine();
                System.out.println("Enter the Fees");
                s.setFees(sc.nextDouble());
            session.persist(s); //mapping 
            System.out.println("Do you want to enter again data?");
            t=sc.nextBoolean();
            }
              
            tx.commit();
            System.out.println("Student inserted Successfully");
        } catch (Exception e) {
            if(tx!=null){
                tx.rollback();
            }
            System.out.println(e.getMessage());
        }finally{
            if(session!=null){
                session.close();
            }
            HibernateUtil.shutdown();
        }
    }
}
