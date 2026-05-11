package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("----- დავალება1 ------");
        Student student1 = new Student();
        student1.name = "Mariam";
        student1.age = 25;
        student1.courseName = "Testing";

        student1.printInfo();
        student1.printStudentInfo();


        System.out.println("----- დავალება2 ------");
        Dog dog1 = new Dog();
        dog1.makeSound();
        System.out.println(dog1.makeSound());


        System.out.println("----- დავალება 3 -----");

        int [] scores = {44, 77, 45, 80, 90, 100};
        for (int i = 0; i <scores.length; i++){
        if (scores[i] > 75){
            System.out.println(scores[i]);
        }
        }


        System.out.println("----- დავალება 4 -----");
        tester tester1 = new tester();
        tester1.printCompany();
        tester1.work();
        tester1.setSalary(500000);
        tester1.printSalary();


        System.out.println("----- დავალება 5 -----");
        studentData data1 = new studentData();
        data1.printName();
        data1.lastName();
        data1.age();

        System.out.println("----- დავალება 6 -----");
        PrintArray obj1 = new PrintArray();
            int[] numebers = {2, 4, 5, 8};
            String[] names = {"Mari", "Ani", "Keti"};
            obj1.printArray(numebers);
            obj1.printArray(names);














    }
}