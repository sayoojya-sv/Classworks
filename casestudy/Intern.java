package org.ictkerala.casestudy;

public class Intern extends Employee {
    private int duration; // in months

    public Intern(int empId, String name, int age, double baseSalary, int duration) {
        super(empId, name, age, baseSalary);
        this.duration = duration;
    }

    //Override
    void displayDetails() {
        greet();
        double bonus = 0.05 * getBaseSalary();
        double totalSalary = getBaseSalary() + bonus;

        System.out.println("\nEmployee ID: " + getEmpId());
        System.out.println("Name: " + name);
        System.out.println("Role: Intern (Part-Time)");
        System.out.println("Duration: " + duration + " months");
        System.out.println("Base Salary: " + getBaseSalary());
        System.out.println("Bonus: 5%");
        System.out.println("Total Salary: " + totalSalary);
    }
}



