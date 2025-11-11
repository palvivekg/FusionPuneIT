package java8features;

import java.util.function.Function;

public class FunctionDemo {
	public static void main(String[] args) {
		
		Function<Integer, Integer> obj1 = number -> number*number;
		int square = obj1.apply(5);
		System.out.println("Square of 5 is :"+square);
		
		square = obj1.apply(10);
		System.out.println("Square of 10 is :"+square);
		
		Function<String, Boolean> obj2 = str -> str.startsWith("H");
		
		System.out.println("Hello starts with H :"+obj2.apply("Hello"));
		System.out.println("Welcome starts with H :"+obj2.apply("WElcome"));
		
	}

}
