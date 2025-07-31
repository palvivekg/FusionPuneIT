package demo;
public class PackageTest{
	public static void main(String[] args) {
		PackageDemo demo = new PackageDemo();
		//demo.message="Hello";//error: message private accessible with PackageDemo class only
		//demo.show();//error : show() is private accessible with Packagedemo class only
		demo.display();
		demo.print();
		demo.myMethod();
	}
}