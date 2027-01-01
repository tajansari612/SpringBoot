package org.springboot;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        Configuration cfg = new Configuration();
//        cfg.configure();
//        cfg.addAnnotatedClass(Student.class);
//        SessionFactory sf = cfg.buildSessionFactory();
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();


        //Create
//        Student s1 = new Student();
//        s1.setRoll_No(101);
//        s1.setName("Ramesh");
//        s1.setDepartment("Electric");
//        s1.setCity("Kolkata");
//        session.persist(s1);
//        session.getTransaction().commit();

        //Read single data by id
//        Student s2 = session.find(Student.class,101);
//        System.out.println("Roll_No: " + s2.getRoll_No());
//        System.out.println("Name: " + s2.getName());
//        System.out.println("Department: " + s2.getDepartment());
//        System.out.println("City: " + s2.getCity());

        //Adding muliple data
//        Student s3 = new Student();
//        s3.setRoll_No(102);s3.setName("Rohit");s3.setDepartment("Comp");s3.setCity("Pune");
//        session.persist(s3);
//
//        Student s4 = new Student();
//        s4.setRoll_No(103);s4.setName("Ram");s4.setDepartment("Civil");s4.setCity("Hyderabad");
//        session.persist(s4);
//
//        Student s5 = new Student();
//        s5.setRoll_No(104);s5.setName("Kareena");s5.setDepartment("Mech");s5.setCity("Mumbai");
//        session.persist(s5);
//
//        session.getTransaction().commit();


        //Reading all data
        List<Student> studentList = session.createQuery("From Student", Student.class)
                .getResultList();

        for(Student s: studentList){
//            System.out.println(s.toString());
        }

        //Reading multiple ids data
        List<Student> studentList2 = session.
                findMultiple(Student.class,new ArrayList<>(Arrays.asList(101,102,103)));
        for(Student s: studentList2){
//            System.out.println(s.toString());
        }


        //Updating data using id
//        Student s6 = session.find(Student.class,103);
//        s6.setDepartment("Civil");
//        session.merge(s6);
//        session.getTransaction().commit();

        //Deleting data
        Student s7 = session.find(Student.class,102);
        session.remove(s7);
        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}