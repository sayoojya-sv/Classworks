package org.ictkerala.casestudy;

public class Manager extends Employee {
    private String department;

    public Manager(int empId, String name, int age, double baseSalary, String department) {
        super(empId, name, age, baseSalary);
        this.department = department;
    }

    //Override
    void displayDetails() {
        greet();
        double bonus = 0.20 * getBaseSalary();
        double totalSalary = getBaseSalary() + bonus;
              
        System.out.println("\nEmployee ID: " + getEmpId());
        System.out.println("Name: " + name);
        System.out.println("Role: Manager (Full-Time)");
        System.out.println("Department: " + department);
        System.out.println("Base Salary: " + getBaseSalary());
        System.out.println("Bonus: 20%");
        System.out.println("Total Salary: " + totalSalary);
    }
}

