package com.learning.keywords;

class Employee {
    int empId;
    String empName;
    static String company = "TechCorp"; // shared by all objects

    Employee(int id, String name) {
        empId = id;
        empName = name;
    }

    void display() {
        System.out.println(empId + " " + empName + " " + company);
    }
}

public class StaticKeywordDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee(201, "Amit");
        Employee e2 = new Employee(202, "Priya");

        e1.display();
        e2.display();
    }
}


//output
//
//201 Amit TechCorp
//202 Priya TechCorp
