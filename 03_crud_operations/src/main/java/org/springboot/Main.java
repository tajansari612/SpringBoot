package org.springboot;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/teacherdb";
        String user = "root";
        String password = "root@123";

        //Getting all data(Read)
        List<HashMap<String,String>> teachers = new ArrayList<>();
        String sql = "select * from teacher";
        try {
            Connection conn = DriverManager.getConnection(url,user,password);
            PreparedStatement statement = conn.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();

            while(rs.next()){
                HashMap<String,String> teacher = new HashMap<>();
                teacher.put("Id",rs.getString("Id"));
                teacher.put("Name",rs.getString("Name"));
                teacher.put("Department",rs.getString("Department"));
                teachers.add(teacher);
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        System.out.println(teachers);


        //Getting single data using id(Read)
        HashMap<String,String> teacher = new HashMap<>();
        String sql2 = "select * from teacher where Id=?";
        try {
            int id = 2;
            Connection conn = DriverManager.getConnection(url,user,password);
            PreparedStatement statement = conn.prepareStatement(sql2);
            statement.setInt(1,id);
            ResultSet rs = statement.executeQuery();

            rs.next();
            teacher.put("Id",rs.getString(1));
            teacher.put("Name",rs.getString("Name"));
            teacher.put("Department",rs.getString(3));

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        System.out.println(teacher);


        //Inserting new data(Create)
        String sql3 = "insert into teacher values(?,?,?)";
        try {
//            int id = 6;
//            String Name = "Nikhil";
//            String Department = "Mech";
            Connection conn = DriverManager.getConnection(url,user,password);
//            PreparedStatement statement = conn.prepareStatement(sql3);
//            statement.setInt(1,id);
//            statement.setString(2,Name);
//            statement.setString(3,Department);
//            statement.executeUpdate();

            HashMap<String,String> teacher2 = new HashMap<>();
            String sql4 = "select * from teacher where Id=6";
            PreparedStatement statement2 = conn.prepareStatement(sql4);
            ResultSet rs2 = statement2.executeQuery();

            rs2.next();
            teacher2.put("Id",rs2.getString("Id"));
            teacher2.put("Name",rs2.getString("Name"));
            teacher2.put("Department",rs2.getString("Department"));
            System.out.println(teacher2);

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }


        //Updating existing data
        int id = 4;
        String Department = "Auto";
        try {
            Connection conn = DriverManager.getConnection(url,user,password);
            String sql5 = "update teacher set Department = ? where Id = ?";
            PreparedStatement statement = conn.prepareStatement(sql5);
            statement.setString(1,Department);
            statement.setInt(2,id);

            int rows = statement.executeUpdate();
            System.out.println("Rows affetced: "+ rows);
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }


        // Deleteting data with id(Delete)
        id = 4;
        try {
            Connection conn = DriverManager.getConnection(url,user,password);
            String sql6 = "delete from teacher where Id=?";
            PreparedStatement statement = conn.prepareStatement(sql6);
            statement.setInt(1,id);
            int rows = statement.executeUpdate();
            System.out.println("Rows affected: " + rows);
            conn.close();

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }


    }
}