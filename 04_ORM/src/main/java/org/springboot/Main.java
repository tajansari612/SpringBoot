package org.springboot;

// ORM stands for Object-Relational Mapping. It is a programming technique (and tool category) that
// lets you interact with a relational database—like MySQL or PostgreSQL—using regular Java objects
// instead of writing raw SQL queries and manually handling JDBC ResultSets.
//
// Think of an ORM as a translator sitting between your Java code and your database:
// Java World (Object-Oriented)                 Database World (Relational)
// Class (User)                                 Table (users)
// Object(new User("Alex"))                     Row (Record)
// Field / Attribute (name, email)              Column (name, email)


// 1. Without ORM (Raw JDBC) vs. With ORM
// Earlier, when you used raw JDBC, reading or saving a user meant writing SQL strings,
// setting ? parameters, and pulling values out of a ResultSet column by column:

//Without ORM (Raw JDBC):
//String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
//try (PreparedStatement stmt = conn.prepareStatement(sql)) {
//        stmt.setString(1, user.getName());
//        stmt.setString(2, user.getEmail());
//        stmt.executeUpdate();
//}

//With ORM (e.g., Hibernate / Spring Data JPA):
//User user = new User("Alex", "alex@example.com");
//userRepository.save(user); // Generates and runs the INSERT SQL automatically

//Under the hood, the ORM still uses JDBC and PreparedStatement—it just writes and executes
// the repetitive boilerplate code for you.

// 2. How Mapping Looks in Java
// In Java, ORM is standardized through JPA (Jakarta Persistence API), with Hibernate being
// the most widely used implementation. You annotate a regular Java class to tell the ORM
// how it maps to a database table:
//@Entity
//@Table(name = "users")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//    private String email;
//
//    // Constructors, getters, and setters
//}


// 3. Why Developers Use ORM (Pros & Trade-offs)
// Advantages:
// Less Boilerplate: Eliminates most manual INSERT, UPDATE, DELETE, and ResultSet-mapping code.
// Database Portability: Changing from MySQL to PostgreSQL usually means updating a driver
// and configuration property rather than rewriting SQL across your app.
// Built-in Safeguards: Automatically uses parameterized queries (helping prevent SQL injection)
// and handles caching and relationship mapping (@OneToMany, @ManyToOne).

// Trade-offs:
// Hidden Performance Pitfalls: Because SQL is generated automatically, poorly configured relationships
// can trigger unnecessary queries (such as the classic N+1 query problem).
// Complex Queries: For heavy analytics, complex joins, or database-specific optimizations, raw SQL
// or native queries are often still the better fit.
public class Main {
    public static void main(String[] args) {

    }
}
