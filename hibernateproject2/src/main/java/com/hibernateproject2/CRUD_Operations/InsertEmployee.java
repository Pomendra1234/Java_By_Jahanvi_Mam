package com.hibernateproject2.CRUD_Operations;

import java.util.Arrays;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject2.Department;
import com.hibernateproject2.Employee;
import com.hibernateproject2.util.HibernateUtil;

public class InsertEmployee {
    public static void main(String[] args) {
        Session session = null;
        Transaction tx=null;

        try {
            session=HibernateUtil.getSessionFactory().openSession();  //to connect with database 
            tx=session.beginTransaction();    //group all operation in one unit
            Scanner sc=new Scanner(System.in);
              Employee s=new Employee();
              System.out.println("Enter the name");
                s.setName(sc.nextLine());
                sc.nextLine();
                System.out.println("Enter the Fees");
                s.setSalary(sc.nextDouble());
                System.out.println("Enter the Email");
                s.setEmail(sc.next());
                sc.nextLine();
                System.out.println("Enter the Department details");
                System.out.println("enter the department name");
                Department d=new Department(sc.nextLine());
                d.setEmployees(Arrays.asList(s));
                s.setDepartment(d);
                session.persist(d);
            session.persist(s); //insert 
            
              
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
