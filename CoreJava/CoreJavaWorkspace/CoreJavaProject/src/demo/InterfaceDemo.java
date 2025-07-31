package demo;

public class InterfaceDemo implements MyInterface1 ,MyInterface2 {
public void show() {
	System.out.println("show() in Interface class !!!");
	
}
public void show(String msg) {
	System.out.println("Show(string)in interface in demo class!!!");
	System.out.println("Message is :"+msg);
}
public static void main(String[] args) {
	//can't create object of interface
	//MyInterface1 demov = new Myinterface1();//error
	MyInterface1 demo = new InterfaceDemo();//up-casting
	demo.show();
	if(demo instanceof MyInterface2) {//for check
	((MyInterface2)demo).show("Hello");//down-casting
	
	
}
	if(demo instanceof InterfaceDemo) {
	((InterfaceDemo)demo).display();//down-casting
}
}
void display() {
	System.out.println("display() in InterFaceDemo class !!!");
}
}
