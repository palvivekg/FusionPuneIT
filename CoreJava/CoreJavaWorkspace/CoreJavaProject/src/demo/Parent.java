package demo;

public class Parent {
	public Parent() {
		this(100);
		System.out.println("parent Default constructor!!!");
	}
public Parent(int number) {
	
	System.out.println("parentr Parametezed constructor :");
	System.out.println("Number is :"+number);
}

}
class Child1 extends Child{
	public Child1(){
		super(50);
		System.out.println("Child1 Default constructor!!!");
		
	}
	public Child1(int number) {
		this();
		System.out.println("Child1 Parametezed constructor :");
		System.out.println("Number is :"+number);
	}
}
