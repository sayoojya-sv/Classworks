package org.ictkerala.education;

public class Main {

	public static void main(String[] args) {
		Person p1=new Student("Anu",21,"Literature");//run-time polymorphism
		Person p2=new Teacher("Sherin",40,55000);
		Person[] people= {p1,p2};
		for(Person p:people) {
			p.displayInfo();
			p.role();
			System.out.println();
		}
//		p1.displayInfo();
//		p2.displayInfo();
//		p1.role();
//		p2.role();
		Payable p=new Teacher("Jose",45,65000);
		p.calculatePay();
	}

}
