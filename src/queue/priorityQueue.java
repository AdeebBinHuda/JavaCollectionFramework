package queue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class priorityQueue {

	public static void main(String[] args) {
		PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());
		
		pq .offer(48);
		pq.offer(14);
		pq.offer(28);
		pq.offer(36);
		
		System.out.println(pq);
		
		pq.poll();//remove the first
		System.out.println(pq);//showing after poll
		
		System.out.println(pq.peek());
		
		
	}
}
