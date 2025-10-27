package org.ictkerala.inheritance;

public class Student extends Person {
	String course;
	
	Student(){
		System.out.println("Student-Default consructor");
	}
	Student(String name,int age,String course){
		super(name,age);
		this.course=course;
	}
	void display() {
		super.display();
		System.out.println("Course: "+course);
	}

}
