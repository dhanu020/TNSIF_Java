package org.tnsif.cg.c2tc.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class Queue_Priority {
	public static void main(String[] args) {
		Queue<Integer>queue=new PriorityQueue<>();
		queue.add(10);
		queue.add(2);
		queue.add(5);
		queue.add(6);
		
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);
		
	}

}
