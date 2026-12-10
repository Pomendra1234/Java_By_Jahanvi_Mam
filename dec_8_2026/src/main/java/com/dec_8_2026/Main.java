package com.dec_8_2026;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.NoResultException;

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
        sc.nextLine();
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

        // College (optional): existing college is reused, otherwise a new one is created
        System.out.println("Enter the College Name (press Enter to skip):");
        String collegeName = sc.nextLine().trim();
        if (!collegeName.isEmpty()) {
            College college;
            try {
                college = session.createQuery("from College where college_Name=:n", College.class)
                        .setParameter("n", collegeName).getSingleResult();
            } catch (NoResultException e) {
                college = new College();
                college.setCollege_Name(collegeName);
            }
            s.setCollege(college);
            college.setStudent(s);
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
            tx = session.beginTransaction();

            // ---------------- College (College <-> Student) ----------------
            t = true;
            loop3: while (t) {
                System.out.println("Do you want to perform some operations on College?");
                System.out.println("1.Insert");
                System.out.println("2.Read");
                System.out.println("3.Update");
                System.out.println("4.Delete");
                System.out.println("5.Read All College");
                System.out.println("6.Add existing Student to College");
                System.out.println("7.Remove Student from College");
                System.out.println("8.Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1 -> {
                        insertCollege(session, sc);
                    }
                    case 2 -> {
                        readCollege(session, sc);
                    }
                    case 3 -> {
                        updateCollege(session, sc);
                    }
                    case 4 -> {
                        deleteCollege(session, sc);
                    }
                    case 5 -> {
                        getAllCollege(session);
                    }
                    case 6 -> {
                        addStudentToCollege(session, sc);
                    }
                    case 7 -> {
                        removeStudentFromCollege(session, sc);
                    }
                    case 8 -> {
                        break loop3;
                    }
                    default -> {
                        System.out.println("Invalid Choice");
                    }
                }
            }
            tx.commit();
            tx = session.beginTransaction();

            // ---------------- Books (Student <-> Book many-to-many) ----------------
            t = true;
            loop4: while (t) {
                System.out.println("Do you want to perform some operations on Books?");
                System.out.println("1.Insert Book");
                System.out.println("2.Assign Book to Student");
                System.out.println("3.Read Books of a Student");
                System.out.println("4.Read All Books");
                System.out.println("5.Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1 -> {
                        insertBook(session, sc);
                    }
                    case 2 -> {
                        assignBookToStudent(session, sc);
                    }
                    case 3 -> {
                        readBooksOfStudent(session, sc);
                    }
                    case 4 -> {
                        getAllBooks(session);
                    }
                    case 5 -> {
                        break loop4;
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

    // =====================================================================
    //                      College methods (College <-> Student)
    // =====================================================================

    private static void insertCollege(Session session, Scanner sc) {
        System.out.println("Enter the Name of College:");
        String name = sc.nextLine();
        College college = new College();
        college.setCollege_Name(name);
        System.out.println("Do you want to set Student also ? (true/false)");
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
            s.setCollege(college);
            college.setStudent(s);
        }
        session.persist(college);
        System.out.println("Inserted College record successfully.");
    }

    private static void readCollege(Session session, Scanner sc) {
        System.out.println("Enter the College ID");
        int id = sc.nextInt();
        sc.nextLine();
        College college = session.find(College.class, id);
        if (college != null) {
            System.out.println(college);
            college.fetch();
            System.out.println("Read College successfully.");
        } else {
            System.out.println("This college is not present.");
        }
    }

    private static void getAllCollege(Session session) {
        List<College> colleges = session.createQuery("from College", College.class).getResultList();
        for (College elem : colleges) {
            System.out.println(elem);
            elem.fetch();
        }
    }

    private static void updateCollege(Session session, Scanner sc) {
        System.out.println("Enter the College ID");
        int id = sc.nextInt();
        sc.nextLine();
        College college = session.find(College.class, id);
        if (college != null) {
            System.out.println("Enter the new Name of College:");
            String name = sc.nextLine();
            college.setCollege_Name(name);
            System.out.println("College updated successfully.");
        } else {
            System.out.println("This college is not present.");
        }
    }

    private static void deleteCollege(Session session, Scanner sc) {
        System.out.println("Enter the College ID");
        int id = sc.nextInt();
        sc.nextLine();
        College college = session.find(College.class, id);
        if (college != null) {
            // cascade = ALL on College.lists: students of this college are deleted too
            session.remove(college);
            System.out.println("College deleted successfully (its students are deleted too).");
        } else {
            System.out.println("This college is not present.");
        }
    }

    private static void addStudentToCollege(Session session, Scanner sc) {
        System.out.println("Enter the College ID");
        int collegeId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Student ID");
        int studentId = sc.nextInt();
        sc.nextLine();
        College college = session.find(College.class, collegeId);
        Student s = session.find(Student.class, studentId);
        if (college == null || s == null) {
            System.out.println("College or Student is not present.");
            return;
        }
        // if the student was in another college, take him out of that list first
        if (s.getCollege() != null) {
            s.getCollege().getLists().remove(s);
        }
        s.setCollege(college);
        college.setStudent(s);
        System.out.println("Student added to College successfully.");
    }

    private static void removeStudentFromCollege(Session session, Scanner sc) {
        System.out.println("Enter the Student ID");
        int studentId = sc.nextInt();
        sc.nextLine();
        Student s = session.find(Student.class, studentId);
        if (s == null) {
            System.out.println("Student is not present.");
        } else if (s.getCollege() == null) {
            System.out.println("This student is not in any college.");
        } else {
            s.getCollege().getLists().remove(s);
            s.setCollege(null);
            System.out.println("Student removed from College successfully.");
        }
    }

    // =====================================================================
    //                 Book methods (Student <-> Book many-to-many)
    // =====================================================================

    private static void insertBook(Session session, Scanner sc) {
        System.out.println("Enter the Title of Book:");
        String title = sc.nextLine();
        System.out.println("Enter the Author:");
        String author = sc.nextLine();
        Book book = new Book(title, author);
        session.persist(book);
        System.out.println("Inserted Book record successfully.");
    }

    private static void assignBookToStudent(Session session, Scanner sc) {
        System.out.println("Enter the Student ID");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Book ID");
        int bookId = sc.nextInt();
        sc.nextLine();
        Student s = session.find(Student.class, studentId);
        Book b = session.find(Book.class, bookId);
        if (s == null || b == null) {
            System.out.println("Student or Book is not present.");
            return;
        }
        s.addBook(b);
        System.out.println("Book assigned to Student successfully.");
    }

    private static void readBooksOfStudent(Session session, Scanner sc) {
        System.out.println("Enter the Student ID");
        int studentId = sc.nextInt();
        sc.nextLine();
        Student s = session.find(Student.class, studentId);
        if (s == null) {
            System.out.println("Student is not present.");
            return;
        }
        System.out.println(s);
        System.out.println("Books of this student:");
        for (Book b : s.getBooks()) {
            System.out.println(b);
        }
    }

    private static void getAllBooks(Session session) {
        List<Book> books = session.createQuery("from Book", Book.class).getResultList();
        for (Book b : books) {
            System.out.println(b);
            System.out.println("Students having this book:");
            b.fetch();
        }
    }

}