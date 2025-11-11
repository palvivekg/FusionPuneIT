package map;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
		
    	LinkedHashMap<String, Integer> map1 = new LinkedHashMap<>();
    	map1.put("Hello",10);
    	map1.put("Hii",100);
    	map1.put("Welcome",100);
    	map1.put("Map",20);
    	map1.put("Collection",30);
    	map1.put("Hello",500);
    	
    	System.out.println("1st LinkedHashMap :"+map1);
    	
    	LinkedHashMap<Employee, String> map2 = new LinkedHashMap<>();
    	map2.put(new Employee(101, "Nisha", 150000), "java Trainer");
    	map2.put(new Employee(102, "Vivek", 250000), "Manager");
    	map2.put(new Employee(103, "Ankush", 220000), "Team Lead");
    	map2.put(new Employee(104, "Harshad", 200000), "Java Trainer");
    	map2.put(new Employee(105, "Sharvil", 350000), "Java Trainer");
    	map2.put(new Employee(105, "Sharvil", 350000), "Manager");
    	
    	
    	System.out.println("Employee and String LinkedHashMap :");
    	Set<Employee> keys = map2.keySet();
    	Iterator<Employee> it1 = keys.iterator();
    	while(it1.hasNext()) {
    		 Employee emp = it1.next();
    		 System.out.println(emp+" :"+map2.get(emp));
    		 
    		 
    	}

    	
	}
}
