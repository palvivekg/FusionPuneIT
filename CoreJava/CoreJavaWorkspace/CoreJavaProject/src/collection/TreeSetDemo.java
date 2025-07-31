package collection;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo {
public static void main(String[] args) {
	TreeSet<Integer> set1 = new TreeSet<>();
	set1.add(10); //Auto-boxing
	set1.add(50);
	set1.add(20);
	set1.add(40);
	set1.add(30);
	set1.add(20);
	set1.add(40);
	set1.add(30);
	
	System.out.println("Integer TreeSet Elements :"+set1);
	
	TreeSet<String> set2 = new TreeSet<>();
	set2.add("hello");
	set2.add("bye");
	set2.add("Hi");
	set2.add("collection");
	set2.add("Welcome");
	set2.add("hello");
	set2.add("bye");
	set2.add("Hi");
	
	System.out.println("String TreeSet Elemets :"+set2 );
	
	TreeSet<Student> set3 = new TreeSet<>(new StudentComparator());
	set3.add(new Student (5,"vivek",95.5f));
	set3.add(new Student (1,"ankush",96.5f));
	set3.add(new Student (2,"Avya",97.5f));
	set3.add(new Student (4,"amit",75.5f));
	set3.add(new Student (3,"sharvil",65.5f));
	set3.add(new Student (4,"Amit",75.5f));
	set3.add(new Student (3,"Sharvil",65.5f));
	
	
	Iterator<Student> it = set3.iterator();
	System.out.println("1st student Treeset elements :");
	while(it.hasNext()) {
		
		System.out.println(it.next());
	}
	System.out.println("------------------------------------------------------------");
	TreeSet<Student> set4 = new TreeSet<>();
	set4.add(new Student (5,"Vivek",95.5f));
	set4.add(new Student (1,"ankush",96.5f));
	set4.add(new Student (2,"Avya",97.5f));
	set4.add(new Student (4,"Amit",75.5f));
	set4.add(new Student (3,"Sharvil",65.5f));
	set4.add(new Student (4,"Amit",75.5f));
	set4.add(new Student (3,"Sharvil",65.5f));
	
	
	it = set4.iterator();
	System.out.println("2nd student Treeset elements :");
	while(it.hasNext()) {
		
		System.out.println(it.next());
	}
}	
}

















