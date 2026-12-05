package com.hibernateproject;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernateproject.util.HibernateUtil;

public class TaskHibernate {
    public static void main(String[] args) {

        /*
         * Todays Task :
         * order by
         * Aggregate functions
         * Display all students.
         * Display students whose fees are greater than 30,000.
         * Display students whose names start with R.
         * Display students in descending order of fees.
         * Find the total number of students.
         * Find average student fees.
         * Update fees of a particular student.
         * Delete students whose fees are below a specified amount.
         */

        
        Session session = null;
        Transaction transaction = null;

        try {
            session=HibernateUtil.getSessionFactory().openSession();
            transaction=session.beginTransaction();

            // ORDER BY

            // List<Student> l=session.createQuery("from Student s order by s.name",Student.class).getResultList();
            // System.out.println("Order By");
            // l.forEach((e)->{
            //     System.out.println(e);
            // });

            // DISPLAY ALL STUDENTS

            // List<Student> l=session.createQuery("from Student",Student.class).getResultList();
            // System.out.println("Display All Students.");
            // l.forEach((e)->{
            //     System.out.println(e);
            // });
            

            // DISPLAY STUDENTS WHOSE FEES GREATER THAN 30000

            // int amount=30000;
            // List<Student> l=session.createQuery("from Student s where s.fees >:amount",Student.class).setParameter("amount",amount).getResultList();
            // System.out.println("DISPLAY STUDENTS WHOSE FEES GREATER THAN 30000.");
            // l.forEach((e)->{
            //     System.out.println(e);
            // });

            // DISPLAY STUDENTS WHOSE NAME STARTS WITH R.
            
            // List<Student> l=session.createQuery("from Student s where s.name like 'r%'",Student.class).getResultList();
            // System.out.println("DISPLAY STUDENTS WHOSE NAME STARTS WITH R.");
            // l.forEach((e)->{
            //     System.out.println(e);
            // });

            // DISPLAY STUDENTS IN DESCENDING ORDER OF FEES.
            
            // List<Student> l=session.createQuery("from Student s order by s.fees desc",Student.class).getResultList();
            // System.out.println("DISPLAY STUDENTS IN DESCENDING ORDER OF FEES.");
            // l.forEach((e)->{
            //     System.out.println(e);
            // });

            // FIND TOTAL NUMBER OF STUDENTS.

            // Long count=session.createQuery("Select count(s) from Student s",Long.class).uniqueResult();
            // System.out.println("FIND TOTAL NUMBER OF STUDENTS.");
            // if(count.equals(null)){
            //     System.out.println("No students");
            //     return;
            // }
            // System.out.println("Total number of students "+count);

            // FIND AVERAGE STUDENT FEES.

            // Double average=session.createQuery("Select avg(s.fees) from Student s",Double.class).uniqueResult();
            // System.out.println("FIND AVERAGE STUDENT FEES.");
            // if(average!=null){
            //     System.out.println("No students");
            //     return;
            // }
            // System.out.println("FIND AVERAGE STUDENT FEES"+average);

            // UPDATE FEES OF A PARTICULAR STUDENT.

            // int id=2;
            // Student s=session.find(Student.class,id);
            // System.out.println("UPDATE FEES OF A PARTICULAR STUDENT.");
            // if(s!=null){
            //     s.setFees(30000d);
            // }else{
            //     System.out.println("there is no student with that id="+id);
            //     return;
            // }
            // session.merge(s);
            // System.out.println("Student Record Updated Succcessfully");

            // DELETE STUDENTS WHOSE FEES ARE BELOW A SPECIFIED AMOUNT
            // Integer rowsAffected=session.createMutationQuery("delete from Student s where s.fees<:amount").setParameter("amount",30000).executeUpdate();
            // System.out.println("DELETE STUDENTS WHOSE FEES ARE BELOW A SPECIFIED AMOUNT.");
            // if(rowsAffected==null || rowsAffected==0){
            //     System.out.println("No rows affected");
            //     return;
            // }else{
            //     System.out.println("rows affected "+rowsAffected);
            // }
            
            

            
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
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
