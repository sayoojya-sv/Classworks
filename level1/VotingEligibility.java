/**
 * 
 */
package org.ictkerala.level1;

import java.util.Scanner;

/*Program to check the eligibility for voting
 * introducing if and if-else statements
 */
public class VotingEligibility {


	public static void main(String[] args) {
		int age;
		System.out.println("Please enter your age: ");
		Scanner sc=new Scanner(System.in);
		age=sc.nextInt();
		if(age>=18)
		{
			System.out.println("Eligible for voting");
			System.out.println("Thanks for your interest.");
		}
		else
		{
			System.out.println("Ineligible for voting");
		}
		
	}

}
