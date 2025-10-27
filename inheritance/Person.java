package org.ictkerala.inheritance;

//hierarchical class

import java.util.Scanner;

public class Person {
	
	String name;
	int age;
	Person(){
		System.out.println("Default constructor");
	}
	Person(String name,int age) 
	{
		this.name=name;
		this.age=age;
	}
	void display() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
	}
		
}


