package org.example;

public class Student extends Person {
    String courseName;
    void printStudentInfo (){
        System.out.println(name);
        System.out.println(age);
        System.out.println(courseName);
    }
}
