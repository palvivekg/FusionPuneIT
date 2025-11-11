package test;

public class Employee {
	private int id;
	private String name;
	private float salary;
	
	public Employee(){
		
		
	}

	public Employee(int id, String name, float salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public int hashCode() {
		return id;
	}
	public String toString(){
		return "Id : " + id + ", Name : " + name + ", Salary : " + salary;
	
	}
	public boolean equals(Object obj){
		if(obj instanceof Employee){
		Employee employee = (Employee) obj;//Down casting because obj refrence of Object so can't access child property
		if(this.id==employee.id  && this.name.equals(employee.name) && this.salary==employee.salary){//check equalit of contenr bases
			return true;
			
		}
		}
		return false;
	}
		
}







