package com.dec_8_2026;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void insertStudent(Session session, Scanner sc) {
        System.out.println("Enter the Name:");
        String name = sc.nextLine();
        System.out.println("Enter the Email:");
        String email = sc.next();
        sc.nextLine();
        System.out.println("Enter the Fees:");
        Double fees = sc.nextDouble();
        sc.nextLine();

        Student s = new Student(email, fees, name);
        System.out.println("Enter the Department (Java,Python,ReactJS,DBMS,HTML,TailWindCSS):");
        String department = sc.next().toLowerCase();
        try{
        Department dept = session.createQuery("from Department where Name=:ids", Department.class)
                .setParameter("ids", department).getSingleResult();
            s.setDepartment(dept);
            dept.setStudent(s);
        }catch(IllegalArgumentException e){
            Department depts=new Department(department);
            depts.setStudent(s);
            s.setDepartment(depts);
        }catch(Exception e){
            Department depts=new Department(department);
            depts.setStudent(s);
            s.setDepartment(depts);
        }
        session.persist(s);
        System.out.println(s);
    }

    public static void readStudent(Session session, Scanner sc) {
        System.out.println("1.Read one Student.");
        System.out.println("2.Read All Student.");
        int choice=sc.nextInt();
        switch(choice){

            case 1->{
        System.out.println("Enter the id");
        int id = sc.nextInt();
        sc.nextLine();
        Student s = session.find(Student.class, id);
        System.out.println(s);
            }
            case 2->{
                List<Student> list=session.createQuery("from Student",Student.class).getResultList();
                for(Student s:list) System.out.println(s);
            }
            default->{
                System.out.println("Invalid Choice");
            }
        }
    }

    public static void updateStudent(Session session, Scanner sc) {
        System.out.println("Enter the id");
        int id = sc.nextInt();
        Student s = session.find(Student.class, id);
        sc.nextLine();
        if (s != null) {
            System.out.println("enter the email ?");
            String email = sc.nextLine();
            s.setEmail(email);
            session.merge(s);
            System.out.println("Update Record successfully");
        }else{
            System.out.println("Data is not present.");
        }
    }

    private static void deleteStudent(Session session, Scanner sc) {
        System.out.println("Enter the id");
        int id = sc.nextInt();
        sc.nextLine();
        Student s = session.find(Student.class, id);
        if (s != null) {
            session.remove(s);
            System.out.println("Student Record Deleted.");
        }else{
            System.out.println("Student record not present.");
        }
    }

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = null;
        Transaction tx = null;
        Session session = null;
        try (Scanner sc = new Scanner(System.in);) {
            factory = cfg.buildSessionFactory();
            session = factory.openSession();
            tx = session.beginTransaction();
            boolean t = true;
            loop: while (t) {
                System.out.println("Do you want to perform some operations on Students?");
                System.out.println("1.Insert");
                System.out.println("2.Read");
                System.out.println("3.Update");
                System.out.println("4.Delete");
                System.out.println("5.Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1 -> {
                        insertStudent(session, sc);
                    }
                    case 2 -> {
                        readStudent(session, sc);
                    }
                    case 3 -> {
                        updateStudent(session, sc);
                    }
                    case 4 -> {
                        deleteStudent(session, sc);
                    }
                    case 5 -> {
                        break loop;
                    }
                    default -> {
                        System.out.println("Invalid Choice");
                    }
                }
                

            }
            tx.commit();
            tx=session.beginTransaction();

            t = true;
            loop2: while (t) {
                System.out.println("Do you want to perform some operations on Department?");
                System.out.println("1.Insert");
                System.out.println("2.Read");
                System.out.println("3.Update");
                System.out.println("4.Delete");
                System.out.println("5.Read All Department");
                System.out.println("6.Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1 -> {
                        insertDepartment(session, sc);
                    }
                    case 2 -> {
                        readDepartment(session, sc);
                    }
                    case 3 -> {
                        updateDepartment(session, sc);
                    }
                    case 4 -> {
                        deleteDepartment(session, sc);
                    }
                    case 5->{
                        getAllDepartment(session);
                    }
                    case 6 -> {
                        break loop2;
                    }
                    default -> {
                        System.out.println("Invalid Choice");
                    }
                }
                

            }
            tx.commit();

        } catch (Exception e) {
            if (tx != null){
                tx.rollback();
            System.out.println("ROLLBACK DONE");
            }
            else
                System.out.println("tx is null");
            System.out.println("Message: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
            factory.close();
        }
    }

    private static void deleteDepartment(Session session, Scanner sc) {
        System.out.println("enter the department id :");
        int id = sc.nextInt();
        sc.nextLine();
        Department dept = session.find(Department.class, id);
        if (dept != null) {
            session.remove(dept);
        } else {
            System.out.println("This department is not present.");
        }
        System.out.println("Deleted successfully");
    }

    private static void getAllDepartment(Session session) {
        List<Department> depts = session.createQuery("from Department", Department.class).getResultList();
        for (Department elem : depts) {
            System.out.println(elem);
            System.out.println("Emloyees in department :");
            elem.fetch();
        }
    }

    private static void updateDepartment(Session session, Scanner sc) {
        System.out.println("enter the department id :");
        int id = sc.nextInt();
        sc.nextLine();
        Department dept = session.find(Department.class, id);
        System.out.println("Enter the Name of Department:");
        String name = sc.nextLine();
        dept.setName(name);
        System.out.println("Updation successfully");
    }

    private static void readDepartment(Session session, Scanner sc) {
        System.out.println("Enter the Department ID");
        int id = sc.nextInt();
        sc.nextLine();
        Department s = session.find(Department.class, id);
        System.out.println(s);
        s.fetch();
        System.out.println("Read Department successfully.`");
    }

    private static void insertDepartment(Session session, Scanner sc) {
        System.out.println("Enter the Name of Department:");
        String name = sc.nextLine();
        Department dept = new Department(name);
        System.out.println("Do you want to set Student also ?");
        boolean t = sc.nextBoolean();
        sc.nextLine();
        if (t) {
            System.out.println("Enter the Name:");
            String names = sc.nextLine();
            System.out.println("Enter the Email:");
            String email = sc.next();
            sc.nextLine();
            System.out.println("Enter the Fees:");
            Double fees = sc.nextDouble();
            sc.nextLine();
            Student s = new Student(email, fees, names);
            s.setDepartment(dept);
            dept.setStudent(s);
        }
        session.persist(dept);
        System.out.println("Inserted Department record successfully.");
    }

}
