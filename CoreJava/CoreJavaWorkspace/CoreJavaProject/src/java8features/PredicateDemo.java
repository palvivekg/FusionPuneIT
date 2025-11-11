package java8features;

import java.util.function.Predicate;

public class PredicateDemo {
	public static void main(String[] args) {
		/*Predicate<Integer> obj1 = number -> {
			if(number% 2==0) {
				return true;
			}
			return false;
			};*/
		
		Predicate<Integer> obj1 = number -> number%2==0; 
		
		System.out.println("2 is  even number :"+obj1.test(2));
		System.out.println("15  is even number :"+obj1.test(15));
		
		Predicate<String> obj2 = str ->str.startsWith("H");
		System.out.println("Hello starts with H:"+obj2.test("Hello"));
		System.out.println("Welcome starts with H :"+obj2.test("Welcome"));
		
	}

}
