package org.ictkerala.arraydemo;

import java.util.Scanner;

public class Employee {
	String id;
	String name;
	int age;
	double salary;
	
//	Employee(String id, String name,int age,double salary){
//		this.id=id;
//		this.name=name;
//		this.age=age;
//		this.salary=salary;		
	
	void getDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the details: ");
		System.out.println("Enter the Employee-id: ");
		id=sc.nextLine();
		System.out.println("Enter the name: ");
		name=sc.nextLine();
		System.out.println("Enter the age: ");
		age=sc.nextInt();
		System.out.println("Enter the salary: ");
		salary=sc.nextInt();
	}
	void display() {
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Salary: "+salary);
	}
	
}
