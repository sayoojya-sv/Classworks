package org.ictkerala.education;

public class Student extends Person {
	String course;
	
	Student(String name,int age,String course){
		super(name,age);
		this.course=course;
	}
	void role() {
		System.out.println(name+ " is a student studying "+course);
	}

}
