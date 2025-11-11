package java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class FilterDemo {
public static void main(String[] args) {
	
	
	List<Integer> numberList = Arrays.asList(10,29,20,30,15,23,45,60,78);
	System.out.println("List of Number :");
	System.out.println(numberList);
	
	
	List<Integer> evenNumber = numberList.stream().filter(number-> number%2==0).collect(Collectors.toList());
	System.out.println("List of even number :");
	System.out.println(evenNumber);
	
	System.out.println("------------------------");
	
	List<String> stringList = Arrays.asList("Hello","welcome","Song");
	System.out.println(stringList);
	List<String> list = stringList.stream().filter(str-> str.startsWith("H")).collect(Collectors.toList());
	System.out.println("List of String starting with H :");
	System.out.println(list);
	
	System.out.println("------------------------");
	
	
	List<Employee> employeeList =
			Arrays.asList(new  Employee(101,"Vivek",15000,"java Trainer3"),
					new  Employee(105,"Aarya",25000,"Manager"),
					new  Employee(102,"Swara",28000,"Manager"),
					new  Employee(104,"Atul",5000000,"Sales Lead"),
					new  Employee(103,"Suraj",800000,"Sales Lead"));
	
	
	System.out.println("List of Employee :");
	for(Employee e : employeeList) {
		System.out.println(e);
			
	}
	System.out.println("------------------");
	
	List<Employee> empList = new ArrayList<Employee>();
	for(Employee e : employeeList) {
		if(e.getSalary()>100000) {
			empList.add(e);
			
		}
	}
	System.out.println("Employee List Salary Greater than 100000 :");
	for(Employee e : empList) {
		System.out.println(e);
	}
	
	
	
}
}
