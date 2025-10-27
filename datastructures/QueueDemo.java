package org.ictkerala.datastructures;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		//Queue<Integer> q=new PriorityQueue<>();
		Queue<Integer> q=new LinkedList<>();
		q.add(67);
		q.add(66);
		q.add(57);
		System.out.println(q);
		q.remove();
		System.out.println(q);
		q.add(88);
		//System.out.println(q.poll());
		System.out.println(q.remove(57));
		Iterator<Integer> it=q.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println(q);
	}

}
