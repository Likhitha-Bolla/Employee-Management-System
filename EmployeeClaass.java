package com.Employee;
import java.time.LocalDate;

public class EmployeeClaass {
    String name;
    int id;
    double salary;
    LocalDate doj;
    String designation;

    EmployeeClaass(String name, int id, double salary,
             LocalDate doj, String designation) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.doj = doj;
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               ", ID: " + id +
               ", Salary: " + salary +
               ", DOJ: " + doj +
               ", Designation: " + designation;
    }
}


	
