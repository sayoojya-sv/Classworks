package org.ictkerala.constructors;

import java.util.Scanner;

public class Sum {
	
	int num1;
	int num2;
	String t;
	//Constructor
	Sum(){
		num1=5;
		num2=7;
	}

//overloaded methods
	void getResult() {
		System.out.println("sum= "+(num1+num2));
	}

	int getResult(int a,int b) {
		num1=a;
		num2=b;
		return num1+num2;
	}
	double getResult(int a, double b) {
		return a+b;
		
	}
	void getResult(String a, String b) {
		System.out.println("Name: "+(a+b));
		
	}
}
