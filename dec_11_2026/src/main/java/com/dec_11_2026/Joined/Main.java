package com.dec_11_2026.Joined;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dec_11_2026.util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        Student student=new Student("Pomendra","pomendram83@gmail.com","Java full stack developer");
        Teacher teacher=new Teacher("Jahanvi mam", "jahanvi80@gmail.com", 40000d);
        

        Session session=null;
        Transaction transaction=null;
        try{
            session=HibernateUtil.getSessionFactory().openSession();
            transaction=session.beginTransaction();
            // session.persist(student);
            // session.persist(teacher);
            // transaction.commit();
            // System.out.println("Student Inserted Successfully.");
            // update(session);
            // transaction.commit();
            
            // System.out.println("Student Updated Successfully.");

            // delete(session);
            // System.out.println("Student deleted Successfully");

            // readAllPerson(session);
            // System.out.println("Student Reading Successfully");

        }catch(Exception e){
            if(transaction!=null){
                transaction.rollback();
            }

        }finally{
            if(session!=null){
                session.close();
            }
            HibernateUtil.shutdown();
        }
        
    }
    public static void readAllPerson(Session session){
        // Person person=session.createQuery("from Person where id=:ids",Person.class).setParameter("ids", 1).uniqueResult();
        // System.out.println(person);

        // Read All Persons
        //  List<Person> person=session.createQuery("from Person ",Person.class).getResultList();
        // for(Person p:person){
        //     System.out.println(p);
        // }

        // Read All Student
        List<Student> person=session.createQuery(" from Student",Student.class).getResultList();

        for(Student i:person){
            System.out.println(i);
        }

    }
    public static void update(Session session){
        // Update Student id is 1
        Student s=session.find(Student.class,1);
        s.setCourse("Cyber security");
        
    }

    public static void delete(Session session) {
        Student s=session.find(Student.class,1);
        if(s!=null){
            session.remove(s);
        }else{
            System.out.println("No record available with this id");
        }
    }
}
