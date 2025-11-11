package collection;

import java.util.Stack;

public class StackDemo {
public static void main(String[] args) {
	Stack<Long> stack1 = new Stack<>();
	stack1.push(100L); //Auto-boxing
	stack1.push(200l);
	stack1.push(400l);
	stack1.push(300l);
	stack1.push(500l);
	stack1.push(400l);
	stack1.push(300l);
	stack1.push(500l);
	
	System.out.println("peek() :");
	System.out.println("Top of stack elements : "+stack1.peek());
	System.out.println("Top of stack elements :"+stack1.peek());
	
	System.out.println("pop() :");
	System.out.println("Top of stack elements : "+stack1.pop());
	System.out.println("Top of stack elements :"+stack1.pop());
}
}
