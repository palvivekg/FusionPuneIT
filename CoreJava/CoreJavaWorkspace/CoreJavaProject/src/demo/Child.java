package demo;

public class Child extends Parent {
public Child(){
	//this(100);
	System.out.println("Child Default constructor!!!");
}
public Child(int number) {
	//super(number);
	this();
System.out.println("Child parameterized constructor!!!");
System.out.println("Number is :"+number);
}
public static void main(String[] args) {
	Child obj = new Child1(10);
}	
}
