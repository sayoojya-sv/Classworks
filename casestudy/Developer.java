package org.ictkerala.casestudy;

public class Developer extends Employee {
    private String programmingLanguage;
    
    public Developer(int empId, String name, int age, double baseSalary, String programmingLanguage) {
        super(empId, name, age, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    //Override
    void displayDetails() {
        greet();
        double bonus = 0.10 * getBaseSalary();
        double totalSalary = getBaseSalary() + bonus;

        System.out.println("\nEmployee ID: " + getEmpId());
        System.out.println("Name: " + name);
        System.out.println("Role: Developer (Full-Time)");
        System.out.println("Language: " + programmingLanguage);
        System.out.println("Base Salary: " + getBaseSalary());
        System.out.println("Bonus: 10%");
        System.out.println("Total Salary: " + totalSalary);
    }
}

