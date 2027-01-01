package org.springboot;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private int Roll_No;
    private String Name;
    private String Department;
    private String City;

    public int getRoll_No() {
        return Roll_No;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public void setRoll_No(int roll_No) {
        Roll_No = roll_No;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Roll_No=" + Roll_No +
                ", Name='" + Name + '\'' +
                ", Department='" + Department + '\'' +
                ", City='" + City + '\'' +
                '}';
    }
}
