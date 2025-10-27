package org.ictkerala.casestudy;

import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Name: ");
            sc.nextLine(); //consume-newline
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Base Salary: ");
            double baseSalary = sc.nextDouble();

            System.out.print("Enter Role (Manager/Developer/Intern): ");
            sc.nextLine();
            String role = sc.nextLine();

            //Using if-else to determine employee-type
            if (role.equalsIgnoreCase("Manager")) {
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                employees[i] = new Manager(id, name, age, baseSalary, dept);
                System.out.println("This employee is Full-Time.");

            } else if (role.equalsIgnoreCase("Developer")) {
                System.out.print("Enter Programming Language: ");
                String lang = sc.nextLine();
                employees[i] = new Developer(id, name, age, baseSalary, lang);
                System.out.println("This employee is Full-Time.");
                                                                                                
            } else if (role.equalsIgnoreCase("Intern")) {
                System.out.print("Enter Internship Duration (in months): ");
                int months = sc.nextInt();
                employees[i] = new Intern(id, name, age, baseSalary, months);
                System.out.println("This employee is Part-Time.");

            } else {
                System.out.println("Invalid Role! Defaulting to Intern.");
                employees[i] = new Intern(id, name, age, baseSalary, 3);
            }
        }
        //Display all employee details using a for loop
        System.out.println("\n--- EMPLOYEE DETAILS ---");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
        sc.close();
    }
}
