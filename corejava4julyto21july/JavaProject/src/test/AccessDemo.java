package test;

public class AccessDemo {
	private String msg;
	
	protected void show(){
		System.out.println("show() with protected acces in AccessDemo class !!!");
		System.out.println("Message is : "+msg);
		
		
	}
public static void main(String[] args) {
	AccessDemo demo = new AccessDemo();
	demo.msg="Hello";
	demo.show();
}
}
