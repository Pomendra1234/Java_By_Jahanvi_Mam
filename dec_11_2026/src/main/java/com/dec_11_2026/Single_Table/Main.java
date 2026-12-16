package com.dec_11_2026.Single_Table;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dec_11_2026.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {
        try {
            // ---------- CREATE ----------
            createStudent("Pomendra", "pomendram83@gmail.com", "Java full stack developer");
            createStudent("Rahul", "rahul@gmail.com", "Python");
            createTeacher("Jahanvi mam", "jahanvi80@gmail.com", 40000d);

            // ---------- READ ----------
            System.out.println("\n--- All Persons (Student + Teacher) ---");
            readAllPersons();

            System.out.println("\n--- Only Students ---");
            readAllStudents();

            System.out.println("\n--- Only Teachers ---");
            readAllTeachers();

            System.out.println("\n--- Person with id 1 ---");
            readPersonById(1);

           
            updateStudentCourse(1, "Java Full Stack + Spring Boot");
            updateTeacherSalary(3, 55000d);

            System.out.println("\n--- After Update ---");
            readAllPersons();

            
            deletePerson(2);

            System.out.println("\n--- After Delete ---");
            readAllPersons();

        } finally {
            HibernateUtil.shutdown();
        }
    }

    

    public static void createStudent(String name, String email, String course) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(new Student(name, email, course));
            tx.commit();
            System.out.println("Student saved: " + name);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public static void createTeacher(String name, String email, double salary) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(new Teacher(name, email, salary));
            tx.commit();
            System.out.println("Teacher saved: " + name);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    

   
    public static void readAllPersons() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Person> list = session.createQuery("from Person", Person.class).list();
            for (Person p : list) {
                printPerson(p);
            }
        }
    }

   
    public static void readAllStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Student> list = session.createQuery("from Student", Student.class).list();
            for (Student s : list) {
                printPerson(s);
            }
        }
    }

    
    public static void readAllTeachers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Teacher> list = session.createQuery("from Teacher", Teacher.class).list();
            for (Teacher t : list) {
                printPerson(t);
            }
        }
    }

    public static void readPersonById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Person p = session.get(Person.class, id);
            if (p == null) {
                System.out.println("No person found with id " + id);
            } else {
                printPerson(p);
            }
        }
    }

   

    public static void updateStudentCourse(int id, String newCourse) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Person p = session.get(Person.class, id);
            if (p instanceof Student) {
                ((Student) p).setCourse(newCourse); 
                tx.commit();
                System.out.println("Student course updated for id " + id);
            } else {
                tx.rollback();
                System.out.println("id " + id + " is not a Student (or not found)");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public static void updateTeacherSalary(int id, double newSalary) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Person p = session.get(Person.class, id);
            if (p instanceof Teacher) {
                ((Teacher) p).setSalary(newSalary);
                tx.commit();
                System.out.println("Teacher salary updated for id " + id);
            } else {
                tx.rollback();
                System.out.println("id " + id + " is not a Teacher (or not found)");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    

    public static void deletePerson(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Person p = session.get(Person.class, id);
            if (p != null) {
                session.remove(p);
                tx.commit();
                System.out.println("Person deleted with id " + id);
            } else {
                tx.rollback();
                System.out.println("No person found with id " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

   

    private static void printPerson(Person p) {
        String extra = "";
        if (p instanceof Student) {
            extra = "Course: " + ((Student) p).getCourse();
        } else if (p instanceof Teacher) {
            extra = "Salary: " + ((Teacher) p).getSalary();
        }
        System.out.println("ID: " + p.getId() + " | Name: " + p.getName()
                + " | Email: " + p.getEmail() + " | " + extra);
    }
}