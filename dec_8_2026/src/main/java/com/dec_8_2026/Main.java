package com.dec_8_2026;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {


    public static void insert(Session session,Scanner sc){
        Student s=new Student("pomendramurkute026@gmail.com", 25599d, "nakul dhull");
        session.persist(s);
        System.out.println(s);
        
    }
    public static void read(Session session, Scanner sc) {
       System.out.println("Enter the id");
       int id=sc.nextInt();
       Student s=session.find(Student.class,id);
       System.out.println(s);
    }

    public static void update(Session session, Scanner sc) {
        System.out.println("Enter the id");
       int id=sc.nextInt();
       Student s=session.find(Student.class,id);
       sc.nextLine();
       if(s!=null){
        System.out.println("Do you want to update ?");
       String email=sc.nextLine();
       s.setEmail(email);
       session.merge(s);
       }
    }
    private static void delete(Session session, Scanner sc) {
        System.out.println("Enter the id");
       int id=sc.nextInt();
       Student s=session.find(Student.class,id);
       if(s!=null){
       session.remove(s);
       }
    }
    public static void main(String[] args) {
        
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory=null;
        Transaction tx=null;
        Session session =null;
        System.out.println("enter");
        try(Scanner sc=new Scanner(System.in);) {
        System.out.println("come");
        factory =cfg.buildSessionFactory();
        session= factory.openSession();

        tx = session.beginTransaction();
        System.out.println("Do you want to insert ?");
        boolean ins=sc.nextBoolean();
        if(ins)
        insert(session,sc);

        System.out.println("Do you want to read ?");
        ins=sc.nextBoolean();
        if(ins)
        read(session,sc);

        System.out.println("Do you want to update ?");
        ins=sc.nextBoolean();
        if(ins)
        update(session,sc);
        
        System.out.println("Do you want to delete ?");
        ins=sc.nextBoolean();
        if(ins)
        delete(session,sc);


        tx.commit();
        
        } catch (Exception e) {
            if(tx!=null) tx.rollback();
            else System.out.println("tx is null");
            System.out.println("Message: "+e.getMessage());
        }finally{
            if(session!=null){
        session.close();
            }
            factory.close();
        }
    }
    
    
    
}
