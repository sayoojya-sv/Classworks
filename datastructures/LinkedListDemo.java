package org.ictkerala.datastructures;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<>();
		ll.add("Anu");
		ll.add("Say");
		ll.add("Sam");
		ll.add("San");
		System.out.println(ll);
		ll.add(0,"Lulu");
		System.out.println("Updated List:"+ll);
		ll.remove(1);//or 11.remove("Anu");
		System.out.println(ll);
		for(int i=0;i<ll.size();i++) {
			System.out.println(ll.get(i) +" ");
		}

	}

}
