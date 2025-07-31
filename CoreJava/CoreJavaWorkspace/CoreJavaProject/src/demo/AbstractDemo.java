package demo;

public abstract class AbstractDemo {
	void show() {
		System.out.println("show() in AbstractDemo class !!!");
	}
abstract void display();
	
public static void main(String[] args) {
	//can't Create Object of abstract type
	//AbstractDemo demo = new AbstractDemo();
	AbstractDemo demo = new AbstractTest(); //up-casting
	demo.show();
	demo.display();
	demo.print("hello");
}
 abstract void print (String msg);
}
