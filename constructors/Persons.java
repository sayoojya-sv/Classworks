package org.ictkerala.constructors;

public class Persons {
	String name;
	String place;
	int age;
	//Non-parametrized constructors
	Persons(){
		name = "Anu";
		place = "Tvm";
		age = 22;
	}
	//parametrized constructors
//	Persons(String n,String p,int a){  //arguments and member variables are different
//		name=n;
//		place=p;
//		age=a;
	
	Persons(String name, String place, int age){//arguments and member variables are same//
		this.name=name;
		this.place=place;
		this.age=age;
	}
	
		
	void display() {
		System.out.println("Name: "+name);
		System.out.println("Place: "+place);
		System.out.println("Age: "+age);
	}

}
