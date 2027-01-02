package org.springboot;

//In Hibernate / JPA, annotations replace old XML mapping files (*.hbm.xml).
// They sit directly on your Java classes and fields to tell Hibernate how to
// map your object-oriented code to relational database tables, columns,
// primary keys, and relationships.

//(Note: Most standard annotations come from the jakarta.persistence package in
// Spring Boot 3+ / Hibernate 6+, or javax.persistence in older versions.)

//1. Core Class & Field Mapping
// AnnotationsAnnotation    Placed On    What It Does
// @Entity                  Class        Marks a Java class as a persistent entity
//                                       mapped to a database table.
// @Table(name = "...")     Class        Specifies the exact database table name
//                                       (otherwise Hibernate uses the class name).
// @Id                      Field        Marks the primary key column of the table.
// @GeneratedValue          Field        Configures how the primary key is auto-generated
//                                       (e.g., GenerationType.IDENTITY for MySQL
//                                       AUTO_INCREMENT).
// @Column                  Field        Customizes column details like name, nullable,
//                                       unique, or length.
// @Transient               Field        Tells Hibernate to ignore this field—do not save
//                                       it in the database.
// @Enumerated              Field        Maps a Java enum to a column (use EnumType.STRING
//                                       to store names instead of brittle index numbers).
// @Temporal                Field        Specifies how legacy java.util.Date maps (DATE,
//                                       TIME, or TIMESTAMP). (Modern LocalDate/LocalDateTime
//                                       usually don't need it.)

//2. A Complete Entity Example
import jakarta.persistence.*;
import java.time.LocalDateTime;

enum Role {
    USER,
    ADMIN
}

@Entity
@Table(name = "users")
class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role; // e.g., USER, ADMIN

    @Transient
    private String tempPasswordConfirm; // Not stored in the DB

    private LocalDateTime createdAt;

    // Constructors, getters, and setters
}

//3. Relationship Mapping Annotations
//These define foreign keys and how tables connect to one another:

//@OneToOne: One row in Table A links to one row in Table B (e.g., User ↔ UserProfile).

//@OneToMany: One parent links to many children (e.g., User → many Orders).

//@ManyToOne: Many children link back to one parent (the side that holds the foreign key column).

//@ManyToMany: Many rows link to many rows using a join table (e.g., Student ↔ Course).

//@JoinColumn(name = "..."): Names the foreign key column on the owning side of the relationship.

//@JoinTable: Customizes the intermediate table name and join columns for @ManyToMany.

public class Main {
    public static void main(String[] args) {

    }
}
