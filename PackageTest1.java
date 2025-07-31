package demo1;
import demo.PackageDemo;
public class PackageTest1{
	public static void main(String[] args) {
		PackageDemo demo = new PackageDemo();
		//demo.message="Hello";//error: message private accessible with PackageDemo class only
		//demo.show();//error : show() is private accessible with Packagedemo class only
		//demo.display();//error : display() is with default access
		//demo.print();//error : print()is with protected
		demo.myMethod();
	}
}