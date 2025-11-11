package java8features;

import java.util.function.Consumer;

public class ConsumerDemo {

	public static void main(String[] args) {
		
		Consumer<Integer> obj1 = number -> System.out.println("Square of :"+number*number);
		
		obj1.accept(5);
		obj1.accept(10);
		
		Consumer<String> obj2 = str -> System.out.println("Message is :"+str);
		
		obj2.accept("Hello");
		obj2.accept("Welcome");
		
	}
}
