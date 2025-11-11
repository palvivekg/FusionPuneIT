package java8features;
@FunctionalInterface
public interface MyInterface1 {

	void print(String msg);
	//void show();//error only one abstract method because @Functionalinterface
	default void show() {
		System.out.println("default implements method show() in MyInterface!! !!");
		
	}
	default void show(String msg) {
		System.out.println("default implements method show(String) in MyInterface!!");
		System.out.println("message is :"+msg);
	}
	static void display() {
		System.out.println("static implements method display () in MyInterface!!");
	}
	
	static void display(int number) {
		System.out.println("static implements method display (int) in MyInterface");
	}
	
	
}
