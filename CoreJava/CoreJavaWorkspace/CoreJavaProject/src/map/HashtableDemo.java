package map;

import java.util.Hashtable;

public class HashtableDemo {
public static void main(String[] args) {
	Hashtable<Double, String> table1 = new Hashtable<>();
	table1.put(35.5, "Hello");
	table1.put(15.5, "Hii");
	table1.put(45.5, "Welcome");
	table1.put(55.5, "Hello");
	table1.put(65.5, "Hello");
	table1.put(15.5, "Hashtable");
	//table1.put(null, "hi"); //null is not allowed in Hashtable 
	
	System.out.println("1st Hashtable :"+table1);
	
	
}
}
