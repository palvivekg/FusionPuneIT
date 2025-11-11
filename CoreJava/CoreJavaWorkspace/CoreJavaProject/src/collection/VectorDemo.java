package collection;

import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo {
public static void main(String[] args) {
	Vector<Integer> vector1 = new Vector<>();
	vector1.addElement(10);//Auto-boxing
	vector1.addElement(50);
	vector1.addElement(20);
	vector1.addElement(50);
	vector1.addElement(20);
	
	System.out.println("Vector elements: ");
	
	Enumeration<Integer> em = vector1.elements();
	while(em.hasMoreElements()) {
		System.out.println(em.nextElement());
		
		
		
	}
	Vector<Employee> vector2 = new Vector<>();
	vector2.addElement(new Employee (101,"VIVEK",12000));
	vector2.addElement(new Employee(102,"Ankush",20000));
	vector2.addElement(new Employee (101,"VIVEK",12000));
	vector2.addElement(new Employee(102,"Ankush",20000));
	
	
	System.out.println("vector of Type Employee ");
	
	Enumeration<Employee> em1 = vector2.elements();
	while(em1.hasMoreElements()) {
		System.out.println(em1.nextElement());
		
	}
	
}
}
