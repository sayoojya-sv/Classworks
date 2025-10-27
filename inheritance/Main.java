package org.ictkerala.inheritance;

public class Main {

	public static void main(String[] args) {
		Teacher t1=new Teacher();
		Teacher t2=new Teacher("Anu",31,"English");
		Student s1=new Student("John",20,"Commerce");
		System.out.println("calling methods");
		t1.display();
		t2.display();
		s1.display();

	}

}
