package com.learning.Collections;

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int compareTo(Student other) {
        if (this.age == other.age)
            return 0;
        else if (this.age > other.age)
            return 1;
        else
            return -1;
    }

    public String toString() {
        return id + " - " + name + " (" + age + ")";
    }
}

public class ComparableInterfaceExample {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(301, "Rahul", 28));
        list.add(new Student(302, "Priya", 24));
        list.add(new Student(303, "Vikram", 26));

        System.out.println("Before Sorting:");
        for (Student s : list)
            System.out.println(s);

        Collections.sort(list);

        System.out.println("\nAfter Sorting by Age:");
        for (Student s : list)
            System.out.println(s);
    }
}

