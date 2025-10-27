package org.ictkerala.teacherproject;
/*
 * to store the data of teacher
 */
import java.util.Scanner;

public class Teacher {
	String id;
	String name;
	int year_of_exp;
	String department;
	String college;
	
	public void setDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the details: ");
		System.out.println("Enter the teachertid: ");
		id=sc.nextLine();
		System.out.println("Enter the name: ");
		name=sc.nextLine();
		System.out.println("Enter the year of experience: ");
		year_of_exp=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the department: ");
		department=sc.nextLine();
		System.out.println("Enter the name of college : ");
		college=sc.nextLine();
	}
	
	public void getDetails() {
		System.out.println("Teacher ID: " +id);
		System.out.println("Name: " +name);
		System.out.println("Year of experience: " +year_of_exp);
		System.out.println("Department: " +department);
		System.out.println("College Name: "+college);
	}

	
}
