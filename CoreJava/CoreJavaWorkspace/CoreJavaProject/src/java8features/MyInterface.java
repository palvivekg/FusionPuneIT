package java8features;

public interface MyInterface {
	default void show() {
		System.out.println("default implements method show() in MyInterface!!!");
		
		
	}

	static void display() {
		System.out.println("static implements display() in MyInterface!!!");
		
	}
	public static void main(String[] args) {
		display();
		MyInterface.display();
		
		//MyInterface.show(); //show() is non-static
		MyInterface obj = new MyInterface() {
			public void show (String msg) {
				System.out.println("Inside show(String) !!!");
				System.out.println("Message is :"+msg);
				
			}
		};
		obj.show();
		obj.show("Hello");
		
	}
	void show(String msg);//abstact method
}
