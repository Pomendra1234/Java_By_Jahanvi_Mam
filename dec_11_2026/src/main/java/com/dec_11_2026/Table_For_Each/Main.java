package com.dec_11_2026.Table_For_Each;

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
            session.persist(student);
            session.persist(teacher);
            transaction.commit();

            readAllPerson(session);
            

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
    private static void readAllPerson(Session session){
        List<Person> persons=session.createQuery("from Person" ,Person.class).getResultList();
        for(Person p:persons){
            if(p instanceof Student s){
                System.out.println(s);
            }
            if(p instanceof Teacher t){
                System.out.println(t);
            }
            
        }
    }
}
