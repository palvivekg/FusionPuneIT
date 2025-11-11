package collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
public static void main(String[] args) {
	
	ArrayList<Object> list1 = new ArrayList();
	list1.add(new Integer(10));//Auto-boxing
	list1.add(20);//Auto-boxing
	list1.add(new Float(20.5f));
	list1.add(50.5);//Auto-boxing
	list1.add("Hello");
	list1.add(new String("hii"));
	list1.add(2, "Welcome");
	list1.add(2, "vivek");
	list1.add(10);//Auto-boxing integer object
	list1.add(20.5f); //Auto-boxing float object
	
list1.add(new Employee(101,"vivek",16000));
list1.add(new Employee(102,"akshay", 15000));
list1.add(new Employee(101,"vivek",16000));
list1.add(new Employee(102,"akshay", 15000));
	
	
  System.out.println("ArrayList Element");
  for(int i =0; i<list1.size();i++) {
	  Object obj = list1.get(i);
	  if(obj instanceof Employee) {
		  Employee emp = (Employee) obj;
		  System.out.println("Id :"+emp.getId()+",name :"+emp.getName()+" ,salary :"+emp.getSalary());
	  }
	  else
	  System.out.println(obj);//get use print one by one
	  
  }
  System.out.println("Arraylist"+list1);
  
 System.out.println("Arraylist contains 20 :"+list1.contains(20));//Auto-boxing
 System.out.println("ArrayList contains Bye :"+list1.contains("by"));
 
 System.out.println("Index of 10:"+list1.indexOf(10));//Auto-boxing
 System.out.println("Last Index of 10 :"+list1.lastIndexOf(10));//Auto-boxing
 System.out.println("Index of 50"+list1.indexOf(50));
 
 System.out.println("Remove Object at 2nd Index:"+list1.remove(2));
 //IndexOutBoundsExeption 
 //System.out.println("Remove object at 20 index :"+list1.remove(20));
 System.out.println("List After remove :"+list1);
 System.out.println("Remove object 20 :"+list1.remove(new Integer(20)));
 System.out.println("List After remove :"+list1);
 System.out.println("remove by :"+list1.remove("bye"));
 
 
 ArrayList<Integer>list2 = new ArrayList<Integer>();
 list2.add(new Integer(10));
 list2.add(20);
 list2.add(50);
 list2.add(40);
 //list2.add(20.5);//We can't store any other object than integer 
 System.out.println("Integer List : "+list2);
 
 ArrayList<String> list3 = new ArrayList<String>();
 list3.add("Hello");
 list3.add("Hi");
 list3.add("Welcome");
 list3.add("Hi");
 list3.add("Welcome");
 list3.add("Hi");
 list3.add("Welcome");
 //list3.add(10); //We can't store any other object than String
 list3.add("20");
 System.out.println("String List :"+list3);
 
 
 
 
 
}
}
