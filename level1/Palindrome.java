/**
 * 
 */
package org.ictkerala.level1;

import java.util.Scanner;

/*To check whether the number is palindrome
 */
public class Palindrome {

	
	public static void main(String[] args) {
		int orgnum,rev=0,num,digit;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		num = sc.nextInt();
		orgnum=num;
		while(num!=0) {
			digit = num % 10;
			rev = rev*10 + digit;
			num = num/10;
		}

		if(orgnum==rev)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		sc.close();

	}
	

}
