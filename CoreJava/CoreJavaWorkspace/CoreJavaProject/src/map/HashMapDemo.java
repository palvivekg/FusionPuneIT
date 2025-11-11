package map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
	HashMap<Integer, String> map1 = new HashMap<>();
	map1.put(10, "Hello");
	map1.put(20, "Hello");
	map1.put(30, "Hii");
	map1.put(40, "Bye");
	map1.put(50, "Hello");
	map1.put(20, "Welcome");
	
	System.out.println("1st HashMap Elements :");
	Set<Integer> keyset = map1.keySet();
	
	Iterator<Integer> it = keyset.iterator();
	while(it.hasNext()) {
	Integer key	= it.next();
	System.out.println(key+" : "+map1.get(key));
		
	}
	System.out.println("------------------------------------------------");
	HashMap<String, Double> map2 = new HashMap<>();
	map2.put("hello", 45.5);
	map2.put("hii", 50.2);
	map2.put("welcome", 35.8);
	map2.put("collection", 75.);
	map2.put("map", 45.5);
	map2.put("hello", 55.5);
	map2.put(null, 66.6);
	map2.put("HashMap", null);
	map2.put(null, 99.6);
	
	System.out.println("2nd HashMap :"+map2);
	
	System.out.println("------------------------------------------------");
	
	HashMap<Employee, String> map3 = new HashMap<>();
	map3.put(new Employee(101, "Nisha", 150000), "java Trainer");
	map3.put(new Employee(102, "Vivek", 250000), "Manager");
	map3.put(new Employee(103, "Ankush", 220000), "Team Lead");
	map3.put(new Employee(104, "Harshad", 200000), "Java Trainer");
	map3.put(new Employee(105, "Sharvil", 350000), "Java Trainer");
	map3.put(new Employee(105, "Sharvil", 350000), "Manager");
	
	
	
	Set<Employee> keys = map3.keySet();
	Iterator<Employee> it1 = keys.iterator();
	while(it1.hasNext()) {
		 Employee emp = it1.next();
		 System.out.println(emp+" :"+map3.get(emp));
		 
		 
	}
	
	
	}
}
