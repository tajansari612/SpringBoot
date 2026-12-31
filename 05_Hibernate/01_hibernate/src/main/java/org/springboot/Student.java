package org.springboot;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private int Roll_No;
    private String Name;
    private String Department;

    public int getRollNo() {
        return Roll_No;
    }

    public void setRollNo(int rollNo) {
        Roll_No = rollNo;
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
}
