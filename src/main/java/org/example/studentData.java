package org.example;

public class studentData implements Interface1, Interface2, Interface3 {

    @Override
    public void printName() {
        System.out.println("Name is Mariam");
    }

    @Override
    public void lastName() {
        System.out.println("Last Name is Melitskauri");
    }

    @Override
    public void age() {
        System.out.println("Age: 25");
    }
}

