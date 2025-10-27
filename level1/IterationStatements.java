/**
 * 
 */
package org.ictkerala.level1;

import java.util.Scanner;

/*To learn the iteration statements - for, while, do-while
 * Program to find the sum of n natural numbers
 */
public class IterationStatements {

	/*
	 * @param args
	 */
	public static void main(String[] args) {
		int sum=0,limit;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit : ");
		limit = sc.nextInt();
// for loop statement
		for(int i=1;i<=limit;i++) {
			if(i==3)continue;
			sum += i;
		}
		System.out.println("for sum="+sum);
// while statement
		int i=1;
		sum=0;
		while(i<=limit) {
			sum+=i;
			i++;		
	}
		System.out.println("while sum="+sum);
		
	// do-while	
		i=1;
		sum=0;
		do
		{
			sum+=i;
			i++;
		}
		while(i<=limit);
	System.out.println("do-while sum="+sum);
	}
}



