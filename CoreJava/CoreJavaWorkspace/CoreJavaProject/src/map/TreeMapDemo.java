package map;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) {
		TreeMap<Integer, String> map1 = new TreeMap<>();
		map1.put(10, "Hello");
		map1.put(50, "Hello");
		map1.put(30, "Hii");
		map1.put(20, "Bye");
		map1.put(30, "Hello");
		map1.put(40, "Welcome");
		//TreeMap will not have null key
		//map1.put(null, "value");
		map1.put(60, null);
		map1.put(70, null);
		
		System.out.println("1st Treemap :"+map1);
		
		TreeMap<String, Integer> map2 =  new TreeMap<>();
		map2.put("Hello", 45);
		map2.put("Hii", 50);
		map2.put("Welcome", 35);
		map2.put("collection", 75);
		map2.put("Map", 45);
		map2.put("Hello", 55);
		map2.put("bye", 55);
		System.out.println("2nd Treemap : "+map2);
		
		
		TreeMap<Product, String> map3 = new TreeMap<>();
		map3.put(new Product(101,"Mobile",15000), "Electronics");
		map3.put(new Product(105,"Laptop",80000), "Electronics");
		map3.put(new Product(102,"Book",500), "Stationary");
		map3.put(new Product(103,"Pen",160), "Stationary");
		map3.put(new Product(104,"Tab",66000), "Electronics");
		map3.put(new Product(104,"Tab",66000), "Medicine");
		
		System.out.println("1st TreeMap of Product and string: ");
		Set<Product> keys = map3.keySet();
		Iterator<Product> it = keys.iterator();
		while(it.hasNext()) {
			Product p = it.next();
			System.out.println(p+":"+map3.get(p));
			
		}
		System.out.println("-------------------------------");
		TreeMap<Product, String> map4 = new TreeMap<>(new ProductComparator());
		map4.put(new Product(101,"Mobile",15000), "Electronics");
		map4.put(new Product(105,"Laptop",80000), "Electronics");
		map4.put(new Product(102,"Book",500), "Stationary");
		map4.put(new Product(103,"Pen",160), "Stationary");
		map4.put(new Product(104,"Tab",66000), "Electronics");
		map4.put(new Product(104,"Tab",66000), "Medicine");
		
		System.out.println("2nd TreeMap of Product and string: ");
		keys = map4.keySet();//not need declartion again
		 it = keys.iterator();//not need declartion again
		while(it.hasNext()) {
			Product p = it.next();
			System.out.println(p+":"+map4.get(p));
			
		}
		
	}
	
}
