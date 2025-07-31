package demo;

public class Calculator {
	void add (int num1,int num2) {
		System.out.println("add(int,int) in calculator class");
		System.out.println("Addition result of :"+num1+" and "+num2+"is :"+(num1+num2));
		
	}
	int add (int n1 , int n2,int n3) {
		System.out.println("add(int,int,int)in calculator class");
		return n1+n2+n3;
	}
	void add(float n1,int n2) {
		System.out.println("add(float,int)in calculator class");
		System.out.println("Addition result of :"+n1+"and "+n2+"is :"+(n1+n2));
	}
	void add(int n1,float n2) {
		System.out.println("add(int,float)in calculator class");
		System.out.println("Addition result of :"+n1+"and "+n2+"is :"+(n1+n2));
	}
	public static void main(String[] args) {
		Calculator obj = new Calculator();
		obj.add(10,20.5f);
		System.out.println("----------------------------------------");
		obj.add(10, 20);
		System.out.println("----------------------------------------");
		obj.add(30.5f, 20);
		System.out.println("----------------------------------------");
		int result =obj.add(10,20, 30);
		System.out.println("Addition result of 10,20,30 is :"+result );
	}

}
