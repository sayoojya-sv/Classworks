package org.ictkerala.datastructures;

public class ExceptionDemo {

	public static void main(String[] args) {
		int a=10,b=2;
		System.out.println("Division");
		try {
		System.out.println(a/b);
		}
		catch(ArithmeticException e) {
			System.out.println("Exception due to division by zero.");
		}
		finally {
			System.out.println("Executed finally block.");
		}
		System.out.println("Completed");
	}

}
