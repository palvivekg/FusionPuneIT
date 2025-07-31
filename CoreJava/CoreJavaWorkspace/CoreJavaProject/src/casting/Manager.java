package casting;

public class Manager extends Employee{

	void m1() {
		System.out.println("m1() from Manager class !!!");
	}
	public static void main(String[] args) {
		Person person = new Person();
		//Employee emp = (Employee)person; //Classcastexception
		//Manager manager = (Manager)person; //classcastexception
		Employee emp = new Employee();
		person = emp; //upcasting
		person.p1();
		((Employee)person).e1(); //downcastings
		//((Manager)person).m1();//classexception
		System.out.println("--------------------------------------------------");
		Manager manager = new Manager();
		person = manager;
		person.p1();
		((Employee)person).e1(); //downcastings
		((Manager)person).m1();
		
		
		
	}
}
