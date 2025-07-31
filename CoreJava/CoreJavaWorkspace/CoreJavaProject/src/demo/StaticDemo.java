package demo;

public class StaticDemo {
private int number;
private static int count;
public void show() {
	System.out.println("Number is :"+number);
	System.out.println("Count is :"+count);
	}
static public void display() {
	//within static method can't access non-static
//System.out.println("Number is :"+number);// error 
	System.out.println("Count  :"+count);
}
static public void main(String[]args) {
	//within static method can't access non-static
	//System.out.println("Number is :"+number);//error
	StaticDemo.count = 100;
	System.out.println("Count is :"+count);
	StaticDemo.display();
	//within static method can't access non-static
	//StaticDemo.show();//error
	StaticDemo demo = new StaticDemo();
	demo.number = 10;
	System.out.println(" demo :Number is :"+demo.number);
	demo.show();
	StaticDemo demo1 = new StaticDemo();
	demo1.number =20;
	System.out.println("demo1 : number is : "+demo1.number);
	
}
}
