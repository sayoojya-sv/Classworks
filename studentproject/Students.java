package org.ictkerala.studentproject;

import java.util.Scanner;



public class Students {

			String id;
			String name;
			int age;
			String department;
			
			public void readDetails() {
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter the details: ");
				System.out.println("Enter the studentid: ");
				id=sc.nextLine();
				System.out.println("Enter the name: ");
				name=sc.nextLine();
				System.out.println("Enter the age: ");
				age=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter the department: ");
				department=sc.nextLine();
				
			}
			
			public void display() {
				System.out.println("Student ID: " +id);
				System.out.println("Name: " +name);
				System.out.println("Age: " +age);
				System.out.println("department: " +department);
			}
				
   }




