package casting;

public class Child extends Parent {
void show() {
	System.out.println("show()in child class !!!");
	
}
int getNumber() {
	System.out.println("int getNumber() in child class !!!");
	return 10;
}
String getMessage() {
	System.out.println("String getMessage() in child class !!");
	return "Hello";
}
Parent getObject() {
	
    System.out.println("Parent getObject() in child class !!!");
    return new Child();
}
public static void main(String[] args) {
	Parent parent = new Child();// up casting
	parent.show(); // child show()
	int number = parent.getNumber();//child getNumber()
	System.out.println("Number is :"+number);
	String msg = parent.getMessage();//child getMessage
	System.out.println("Message is :"+msg);
	parent.getObject();//child getObject()
	System.out.println("----------------------------------------------");
	
	parent = new Parent();
	parent.show(); // parent show()
	 number = parent.getNumber();//parent getNumber()
	System.out.println("Number is :"+number);
	 msg = parent.getMessage();//parent  getMessage
	System.out.println("Message is :"+msg);
	parent.getObject();//parent getObject()
}

}
