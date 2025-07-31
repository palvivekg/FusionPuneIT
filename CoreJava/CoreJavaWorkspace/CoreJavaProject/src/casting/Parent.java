package casting;

public class Parent {
void  show() {
	System.out.println("show() in Parent class !!!");
	
}
int getNumber(){
	System.out.println("int getNumber() in Parent class !!!");
	return 100;
}
String getMessage() {
	System.out.println("String getMessage() in parent class !!");
	return "Welcome";
}
	Parent getObject() {
		
       System.out.println("Parent getObject() in parent class !!!");
       return this;
}
	
}
