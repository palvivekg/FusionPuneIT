package demo;
public class PackageDemo{
	private String message;
	private void show(){
		System.out.println("private show() in PackageDemo class !!!");


	}
	void display(){
		System.out.println("display() with default access in  PackageDemo class !!!");

	}
	protected void print(){
		System.out.println("print() with protected access in  PackageDemo class !!!");

	}
	public void myMethod(){
		System.out.println("myMethod() with public access in PackageDemo class !!!");

	}
	public static void main(String[] args) {
		PackageDemo demo = new PackageDemo();
		demo.message="Hello";
		demo.show();
		demo.display();
		demo.print();
	}
}