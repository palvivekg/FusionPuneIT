package demo;



public class MethodOverloadingDemo {
void show() {
	System.out.println("show()in MethodOverloadingDemo class  !!!");
}
String show(String msg) {
	System.out.println("show(String) in MethodOverloadingDemo class !!!");
	return msg;
}
void show (String msg,int number) {
	System.out.println("show(String ,int)in MethodOverloadingDemo class !!!");
	System.out.println("Message is :"+msg);
	System.out.println("Number is :"+number);
}
void show (int number ,String msg) {
	System.out.println("show(int,String)in MethodOverloadingDemo class !!!");
	System.out.println("Message is :"+msg);
	System.out.println("Number is :"+number);
}

public static void main(String[] args) {
	MethodOverloadingDemo demo = new MethodOverloadingDemo();
	String message = demo.show("hello");
	System.out.println("messge is :"+message);
	demo.show("hii",10);
	demo.show();
	demo.show(50,"welcome");
	
}
}








