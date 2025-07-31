package collection;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
public static void main(String[] args) {
	HashSet<Integer> set1 = new HashSet<>();
	set1.add(10);//Auto-boxing
	set1.add(50);
	set1.add(20);
	set1.add(40);
	set1.add(30);
	set1.add(20);
	set1.add(40);
	set1.add(30);
	set1.add(20);
	set1.add(40);
	set1.add(30);
	
	//can't store dublicate because uniq collection
	
	System.out.println("Integer hasSet Elements ");
	Iterator<Integer> it1 = set1.iterator();
	while(it1.hasNext()) {
		System.out.println(it1.next());
	}
	
	HashSet<String> set2 = new HashSet<>();
	set2.add("hello");
	set2.add("Hello");
	set2.add("Hii");
	set2.add("Bye");
	set2.add("Welcome");
	set2.add("Hello");
	set2.add("Hii");
	set2.add("Bye");
	System.out.println("String Hashset Elements "+set2);
	
	HashSet<Product> set3 = new HashSet<>();
	set3.add(new Product(101, "Mobile", 12000, "Electronics"));
	set3.add(new Product(105, "Book",500, "Stationary"));
	set3.add(new Product(14, "Laptop",55000, "Electronics"));
	set3.add(new Product(2, "pen", 130, "Stationary"));
	set3.add(new Product(103, "Tab", 14000, "Electronics"));
	set3.add(new Product(101, "Mobile", 12000, "Electronics"));
	set3.add(new Product(105, "Book",500, "Stationary"));
	set3.add(new Product(101, "Mobile", 1200, "Electronic"));
	set3.add(new Product(105, "Book",500, "Stationary"));
	
	System.out.println("Product hashset Elements :");
	Iterator<Product> it2 = set3.iterator();
	
	while(it2.hasNext()) {
		System.out.println(it2.next());
	}
}

}
