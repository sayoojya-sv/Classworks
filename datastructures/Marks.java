package org.ictkerala.datastructures;

import java.util.Scanner;

public class Marks {

	public static void main(String[] args) {
		int[] marks= {20,30,40,20};
		System.out.println(marks.length);
		for(int i=0;i<marks.length;i++) {
			System.out.println(marks[i]);
		}
		int[] scores=new int[5];//declaring an array upto 5 integers value
//		scores[5]=90;//ArryaIndex is not within 0-4;so exception raised
		System.out.println("Enter scores of 3 subject");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<3;i++) {
			scores[i]=sc.nextInt();
		}
		sc.close();
		for(int i=0;i<3;i++) {
			System.out.println(scores[i]);
		}

	}

}
