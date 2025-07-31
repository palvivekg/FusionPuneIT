package demo;

public class SubClass extends SuperClass {
	void show (String str) {
		System.out.println("show(String) in SubClass!!!");
		System.err.println("Message is :"+str);
	}
	void show() {
		System.out.println("show()in SubClass ");
	}
	public static void main(String[] args) {
		SubClass obj = new SubClass();
		obj.show();
		obj.show("Hello");
		System.out.println("------------------------------");
		
		SuperClass demo = new SuperClass();
		demo.show(); //SuperClass show()
		
		
		demo = obj; //upcasting
		demo.show(); //SubClass show()
		((SubClass)demo).show("50"); //downcasting
		obj = (SubClass)demo; //downcasting
		obj.show("hi");
		
		//obj = (SubClass) new SuperClass(); //classCastException
		
		demo = new SuperClass();
		if(demo instanceof SubClass) {
			
		obj = (SubClass) demo; //downcasting
		obj.show("Welcome");
		
		}	
	}

}
