package org.springboot;

//To set up JDBC (Java Database Connectivity) for MySQL in a Java project, you need
//the MySQL JDBC driver (mysql-connector-j), a running MySQL database, and a short block
// of Java code using DriverManager to establish the connection.
// Since you're already familiar with Maven, the cleanest way to set this up is by
// adding the driver dependency to your pom.xml.
// 1.Add the MySQL JDBC Driver to Maven:
// Open your pom.xml and add the official MySQL Connector/J dependency inside <dependencies>:
//XML
//<dependency>
//    <groupId>com.mysql</groupId>
//    <artifactId>mysql-connector-j</artifactId>
//    <version>8.4.0</version>
//</dependency>

//2.Prepare Your MySQL Database and Table:Make sure your MySQL server is running,
//then create a sample database and table using the MySQL CLI, MySQL Workbench,
// or another SQL client

//3. Write Java program that opens a connection to the database, runs a SQL query,
//reads the returned rows, and cleans up resources.

//i. Importing the java.sql Package
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//JDBC is a standard set of interfaces built into Java (java.sql). Your code talks to these
//interfaces, while the mysql-connector-j driver you added in Maven provides the actual
//MySQL-specific implementation behind the scenes.
public class Main {
    public static void main(String[] args) {
//        ii. Connection Details (The JDBC URL
        String url = "jdbc:mysql://localhost:3306/teacherdb";
        String user = "root";
        String password = "root@123";

//        The JDBC URL tells DriverManager which driver to use and where to find the database:
//        jdbc: — Identifies this as a JDBC connection.
//        mysql: — Tells Java to load the MySQL driver (mysql-connector-j).
//        localhost:3306 — The server address (localhost means your own computer) and MySQL's default port (3306).
//        /demo_db — The specific database name to connect to.

//        iii. Opening Resources with try-catch
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement sql = conn.prepareStatement("select Name from teacher where Id = 1");
            ResultSet rs = sql.executeQuery();
            rs.next();
            System.out.println(rs.getString("Name"));
            conn.close();
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }

//        Each object has a specific job:
//        Connection: Represents the active network session between your Java program and
//        the MySQL server.
//        PreparedStatement: Holds your pre-compiled SQL query. It is preferred over a plain
//        Statement because it prevents SQL injection when passing user input with ?
//        placeholders (e.g., WHERE id = ?).
//        ResultSet: Acts like a table of rows returned by your SELECT query. Initially,
//        an invisible cursor sits before the first row.
    }
}

// Statement vs PreparedStatement
// In JDBC, both run SQL queries, but they differ mainly in security, performance, and how they handle data:

// Statement sends a plain, hardcoded SQL string directly to the database.
// Downside: Vulnerable to SQL injection if you concatenate user input, and the database has to re-parse
// the query every time it runs.
// Use for: Static queries with no user input (like CREATE TABLE).

// PreparedStatement uses a pre-compiled SQL template with ? placeholders for values.
// Advantage: Prevents SQL injection (user input is treated strictly as data, not SQL code) and runs faster
// when executing the same query repeatedly with different values.
// Use for: Almost all SELECT, INSERT, UPDATE, and DELETE operations involving variables.
//
// Quick rule of thumb: Use PreparedStatement by default unless you have a completely static query with zero user input.