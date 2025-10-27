/**
 * 
 */
package org.ictkerala.level1;

import java.util.Scanner;

/*To find whether the number is even/odd
 * 
 */
public class EvenOdd {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		num = sc.nextInt();
		if((num%2)==0)
			System.out.println("the number is even");
		else
			System.out.println("the number is odd");

	}

}
