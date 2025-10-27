package org.ictkerala.education;

public class Teacher extends Person implements Payable {
	double salary;
	
	public Teacher(String name,int age,double salary){
		super(name,age);
		this.salary=salary;
	}
	void role() {
		System.out.println(name+" is a teacher");
		
	}
	public void calculatePay(){
		System.out.println(name+ " : Monthly salary:Rs "+salary);
	}

}
