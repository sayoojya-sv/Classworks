package org.ictkerala.inheritance;

public class Teacher extends Person{
	String subject;
	
	Teacher(){
		System.out.println("Teacher-Default constructor");
	}
	Teacher(String name,int age,String subject){
		super(name,age);
		this.subject=subject;
	}
	void display() {
		super.display();
		System.out.println("subject: "+subject);
	}

}
