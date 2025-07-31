package demo;

public class ConstructorDemo {
	public ConstructorDemo(int number) {
		System.out.println("Parameterized constuctor in ConstructorDemo class");
		System.out.println("number is :"+number);
	}
	public ConstructorDemo() {
		System.out.println("Default constuctor in ConstructorDemo class");
		
		
	}
	public ConstructorDemo(String msg) {
		System.out.println("Parameterized constuctor in ConstructorDemo class");
		System.out.println("message is :"+msg);
	}
	public static void main(String[] args) {
		ConstructorDemo demo =new ConstructorDemo();
		demo = new ConstructorDemo(10);
		demo = new ConstructorDemo("hello");
		
	}

}
