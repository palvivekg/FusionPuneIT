package demo;

public class FinalDemo {
private int number;
private final int COUNT = 100;
public static void main(String[] args) {
	FinalDemo demo = new FinalDemo();
	demo.number = 10;
	//COUNT is final means constant : Can't change it's value
	//demo.COUNT = 200; //error
	//demo.COUNT++; //error
	
	System.out.println("Number is :"+demo.number);
	System.out.println("COUNT is :"+demo.COUNT);
	demo.show();//FinalDemo show()
	demo = new FinalTest();//up-casting
	demo.show();//FinalTest show()
		
}
void show() {
	System.out.println("show()is FinalDemo class");
	
}
final void display() {
	System.out.println("display() is FinalDemo class");
	
}


}
