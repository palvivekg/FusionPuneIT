package collection;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDqueDemo {
public static void main(String[] args) {
	
	Deque<Integer> queue = new ArrayDeque<>();
	queue.add(10); //Auto-boxing
	queue.addFirst(20);//add element at front end
	queue.addLast(50);//add element at rare end\
	queue.add(20);
	queue.addLast(10);
	queue.addFirst(100);
	queue.addFirst(200);
	
	
	System.out.println("ArrayDque element ;"+queue);
	
	
	//get element from front end
	System.out.println("Get 1st element :"+queue.getFirst());//use for get element first end 
	System.out.println("Get 1st element :"+queue.peekFirst());//use for get element first end 
	System.out.println("Get 1st element :"+queue.pollFirst());//use for get element first end 
	System.out.println("Get 1st element after poll  :"+queue.getFirst());//100
	
	//get element from rare end
		System.out.println("Get 1st element :"+queue.getLast());//use for get element last end 
		System.out.println("Get 1st element :"+queue.peekLast());//use for get element last end 
		System.out.println("Get 1st element :"+queue.pollLast());//use for get element last end 
		System.out.println("Get 1st element after poll  :"+queue.getLast());//20
		
	
}
}
