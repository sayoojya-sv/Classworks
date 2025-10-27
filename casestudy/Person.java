package org.ictkerala.casestudy;

public abstract class Person {
	String name;
    int age;

    void greet() {
        System.out.println("Welcome to ICT Solutions Pvt. Ltd.");
    }

    abstract void displayDetails();


}
