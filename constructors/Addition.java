package org.ictkerala.constructors;
/*compile-time polymorphism
 */
import java.util.Scanner;

public class Addition {

	public static void main(String[] args) {
		Sum s=new Sum();
		s.getResult();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the values: ");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int result=s.getResult(num1,num2);
		System.out.println(result);
		double r=s.getResult(2,4.5);
		System.out.println("Sum= "+r);
		s.getResult("Lekshmi ","priya");
		//System.out.println("Name: "+t);
	}

}
