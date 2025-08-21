package com.assignment1.utilities;

import com.assignment1.employee.Employee;

public class Employeesutilities {
    
    public static void displayEmployee(Employee emp) {
        emp.show();
        System.out.println("---");
    }
    
    public static void showInfo(String message) {
        System.out.println(message);
    }
}
