package org.ictkerala.datastructures;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args){
		Stack<String> names=new Stack<>();
		names.push("Amy");
		names.push("Cathy");
		names.push("Lulu");
		names.push("Lily");
		System.out.println(names);
		System.out.println(names.pop());
		System.out.println(names);
		System.out.println(names.pop());
		System.out.println(names);
		System.out.println(names.peek());
		System.out.println(names);
	}
}
