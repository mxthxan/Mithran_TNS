package com.assignment1.employee;

public class Developer extends Employee {
    private String language;
    
    public Developer(String name, int id, String language) {
        super(name, id);
        this.language = language;
        this.department = "Development";
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void show() {
        super.show();
        System.out.println("Language: " + language);
    }
}
