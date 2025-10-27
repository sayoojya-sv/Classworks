package org.ictkerala.datastructures;

public class StudentMain {

	public static void main(String[] args) {
		Student[] s=new Student[5];
		s[0]=new Student(1,"Anu");
		s[1]=new Student(2,"Bincy");
		s[2]=new Student(3,"Cathy");
		s[3]=new Student(4,"Devu");
		s[4]=new Student(5,"Reenu");
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i].roll_number);
			System.out.println(s[i].name);
		}
	}

}
