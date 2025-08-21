package com.assignment1.employee;

public class Employee {
    private String name;
    private int id;
    protected String department;
    
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }
    
    public void show() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}
