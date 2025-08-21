package com.assignment1.employee;

public class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, int id, int teamSize) {
        super(name, id);
        this.teamSize = teamSize;
        this.department = "Management";
    }
    
    public int getTeamSize() {
        return teamSize;
    }
    
    public void show() {
        super.show();
        System.out.println("Team Size: " + teamSize);
    }
}
