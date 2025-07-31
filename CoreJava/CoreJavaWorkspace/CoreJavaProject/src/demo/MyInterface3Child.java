package demo;

public class MyInterface3Child implements MyInterface3 {

	@Override
	public void show() {
		System.out.println("show()in Myinterface3Child class!!!"); 
		
	}

	@Override
	public void show(String msg) {
		System.out.println("show(String)in Myinterface3Child class!!!"); 
	System.out.println("message is :"+msg);
		
	}

	@Override
	public void display() {
		System.out.println("display()in Myinterface3Child class!!!"); 
		
	}
	public static void main(String[] args) {
		MyInterface1 obj = new MyInterface3Child();//up-casting
		obj.show();
		((MyInterface2)obj).show("Hello");//downCasting
		((MyInterface3)obj).display();//downcasting
	}

}
