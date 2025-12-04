package queue;

import java.util.LinkedList;
import java.util.Queue;

public class learnLibkedList {
     public static void main(String[] args) {
		Queue<Integer> queue=new LinkedList<>();
		queue.offer(3);
		queue.offer(6);
		queue.offer(9);
		queue.offer(12);
		System.out.println(queue);
		
		System.out.println(queue.poll());//taking the first element
		
		System.out.println(queue);//after poll
		
		System.out.println(queue.peek());
	}
}
