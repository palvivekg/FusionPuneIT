package java8features;

import java.util.function.Supplier;

public class SupplierDemo {
	public static void main(String[] args) {
		
		Supplier<Integer> obj1 = () -> 5*5;
		
		System.out.println("Square of 5 :"+obj1.get());
		
		Supplier<Integer> obj2 = () -> 10*10;
		System.out.println("Square of 10 :"+obj2.get());
		
		
	}

}
