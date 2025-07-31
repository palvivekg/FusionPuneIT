package demo;

public class AbstractTest extends AbstractDemo{
void display () {
	System.out.println("display() in AbstractTest child class !!!");
}
void print (String msg) {
	System.out.println("print(String) in AbstractTest child class !!! ");
	System.out.println("Message is :"+msg);
}
}
