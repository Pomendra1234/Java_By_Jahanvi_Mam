package com.dec_16_2026;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dec_16_2026.util.HibernateUtil;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // Use Path class
                File file = new File("example.txt");
        Path path = file.toPath();
        System.out.println("Converted Path: " + path);
        try{
        // if (f.createNewFile()) {
        //     System.out.println("File is created.");
        // }else{
        //     System.out.println("File is already created");
        // }
        Thread t1=new Thread(()->{
            String name="Student";
            generateFile(name,f);
        },"Thread-1");
        Thread t2=new Thread(()->{
            String name="Employee";
            generateFile(name,f);
        },"Thread-2");
        Thread t3=new Thread(()->{
            String name="Teacher";
            generateFile(name,f);
        },"Thread-3");


        
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        
        
        System.out.println("File Data Saved");

    }catch(Exception e){
        System.out.println("Message :"+e.getMessage());
    }finally{
        HibernateUtil.shutdown();
    }
    }

    synchronized private static void generateFile(String name,File f) {
        Session session=null;
        Transaction transaction=null;
        try(FileWriter fw=new FileWriter(f,true);){
            if(name.equals("Student")){
                session=HibernateUtil.getSessionFactory().openSession();
                transaction=session.beginTransaction();
                List<Student> students=session.createQuery("from "+name,Student.class).getResultList();
                transaction.commit();
                fw.write("\nStudent Data"+"\n");
                fw.flush();
                for(Student s : students){
                    fw.write(s.toString());
                    System.out.println(s);
                    fw.flush();
                } 

            }else if(name.equals("Employee")){
                session=HibernateUtil.getSessionFactory().openSession();
                transaction=session.beginTransaction();
                List<Employee> employees=session.createQuery("from "+name,Employee.class).getResultList();
                transaction.commit();
                fw.write("\nEmployee Data"+"\n");
                fw.flush();
                for(Employee s : employees){
                    fw.write(s.toString());
                    System.out.println(s);
                    fw.flush();
                } 
            }else if(name.equals("Teacher")){
                session=HibernateUtil.getSessionFactory().openSession();
                transaction=session.beginTransaction();
                List<Teacher> teachers=session.createQuery("from "+name,Teacher.class).getResultList();
                transaction.commit();
                fw.write("\nTeacher Data"+"\n");
                fw.flush();
                for(Teacher s : teachers){
                    fw.write(s.toString());
                    System.out.println(s);
                    fw.flush();
                } 
            }
            
        }catch(Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            System.out.println("Meassage : "+e.getMessage());

        }finally{
            if(session!=null){
                session.close();
            }
            // HibernateUtil.shutdown();
          
        }
    }
}
