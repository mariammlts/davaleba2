package org.example;

public class tester extends employee{
    public String name = "Mariam";
    String city = "Rustavi";
    private int salary;

    @Override
    void work() {
        System.out.println("ტესტირება");
    }

    public void setSalary(int salary){
        this.salary = salary;
    }

    void printSalary(){
        System.out.println("ხელფასი: " + salary);
    }
}
