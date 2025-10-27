package org.ictkerala.casestudy;

public class Employee extends Person {
    private int empId;
    private double baseSalary;
    private final String companyName = "ICT Solutions Pvt. Ltd.";

    public Employee(int empId, String name, int age, double baseSalary) {
        this.empId = empId;
        this.name = name;
        this.age = age;
        this.baseSalary = baseSalary;
    }
    
    public int getEmpId() { 
    	return empId; 
    	}
    public void setEmpId(int empId){
    	this.empId = empId;
    	}

    public double getBaseSalary() { 
    	return baseSalary;
    	}
    public void setBaseSalary(double baseSalary) { 
    	this.baseSalary = baseSalary; 
    	}

    public String getCompanyName() {
    	return companyName; 
    	}

    //Override
    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
    }
}

