package org.example;

public class Employee {

    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getDescription() {
        return "Employee: " + name + ", salary: " + salary;
    }
}