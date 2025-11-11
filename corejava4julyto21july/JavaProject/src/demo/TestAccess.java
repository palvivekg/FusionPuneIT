package demo;

import test.AccessDemo;

public class TestAccess extends AccessDemo {
	public static void main(String[] args) {
		AccessDemo demo = new TestAccess();//up casting
		//demo.msg="Hello";
		((TestAccess)demo).show();//down casting : should be refrence of child and object of child then access 
		
		TestAccess obj = new TestAccess();
		obj.show();
	}

}
