/**
 * 
 */
package org.ictkerala.level1;

import java.util.Scanner;

/*To familiarize the concept of switch in java
 *Read the favorite color from the user and prompt the result 
 */
public class Colors {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String color;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the color: ");
		color=sc.nextLine();
		//switch
		switch(color) {
		case "red":System.out.println("Wow!, its a beautiful choice");
				   break;
		case "blue":System.out.println("Yes, blue is my favourite color");
					break;
		case "green":System.out.println("Thats nice, green is always a cool color");
		            break;
		default:System.out.println("Its not in our list, but its also a good color");
		}
		sc.close();
	}

}
