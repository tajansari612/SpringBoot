package org.springboot;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// Hibernate is the most popular ORM (Object-Relational Mapping) framework in Java.
// It sits between your Java application and your relational database (like MySQL, PostgreSQL,
// or Oracle) and automatically translates Java objects into SQL queries and database rows
// back into Java objects.
//Under the hood, Hibernate still uses JDBC—you just don't have to write the repetitive
// PreparedStatement and ResultSet code yourself.

//1. Hibernate vs. JPA vs. Spring Data JPA
//These three terms are often mentioned together, and they represent different layers of the same stack:
//JPA (Jakarta Persistence API): The specification (set of interfaces and annotations like @Entity,
// @Id, @OneToMany). It defines what an ORM should do, not how.
//Hibernate: The implementation of JPA. It is the actual engine that generates SQL, manages caching,
// and talks to the database via JDBC.
//Spring Data JPA: A Spring layer on top of JPA/Hibernate that generates repository implementations
// (save(), findById(), findAll()) automatically so you write even less code.

//2. Core Architecture: How Hibernate Works
//Hibernate manages your data through a few key building blocks:
//SessionFactory: A heavyweight object created once when your app starts. It reads your database
// configuration and entity mappings and acts as a factory for sessions.
//Session (or JPA EntityManager): A lightweight, short-lived object representing a single unit of
// work/conversation with the database. It handles persist, find, merge, and remove operations.
//Persistence Context (First-Level Cache): Hibernate keeps track of every entity loaded in the
// current Session. If you fetch the same user twice in one transaction, Hibernate returns it from
// memory instead of hitting the database again.

//3. Key Features You Get Out of the Box
//Database Independence (Dialects): By switching Hibernate's Dialect (e.g., from MySQL to PostgreSQL),
// Hibernate automatically adjusts the SQL syntax it generates.
//Dirty Checking: Inside a transaction, if you load a User, call user.setEmail("new@example.com"),
// and commit—Hibernate automatically generates and runs the UPDATE SQL without you calling save().
//Caching: Supports First-Level Cache (per session, enabled by default) and optional Second-Level
// Cache (shared across sessions using providers like Ehcache or Redis).
//Schema Generation (ddl-auto): Can automatically create or update database tables from your Java
// @Entity classes during development.
public class Main {
    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();       // Check for resources/hibernate.cfg.xml (hibernate configuration file)
        cfg.addAnnotatedClass(org.springboot.Student.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Student s1 = session.find(Student.class,2);
        System.out.println(s1.getName());
    }
}