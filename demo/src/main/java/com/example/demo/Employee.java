package com.example.demo;

public class Employee {
    private String name;
    private int salary;

    // Default constructor (required for some frameworks like Jackson, JPA, etc.)
    public Employee() {
    }

    // Parameterized constructor
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for salary
    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Optional: toString() method
    @Override
    public String toString() {
        return "Employee{name='" + name + "', salary=" + salary + "}";
    }
}
