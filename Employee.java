public class Employee{
	//Data member of Employee
	int id;//int a=10
	String name;
	float salary;
	String designation;
	public static void main(String[] args) {
		//Creating object
		Employee emp = new Employee();

		//initializing data member
		emp.id = 101;
		emp.name = "vivek";
		emp.salary = 12000.00f;
		emp.designation = "java Trainer";
		System.out.println("Employee details :");
		System.out.println("ID:"+emp.id);
		System.out.println("Name :"+emp.name);
		System.out.println("Salary :"+emp.salary);
		System.out.println("Designation :"+emp.designation); 
        System.out.println("---------------------------");

        Employee emp1 = new Employee();
        emp1.id = 102;
		emp1.name = "Ankush";
		emp1.salary = 19000.00f;
		emp1.designation = "Manager";
		System.out.println("Employee details :");
		System.out.println("ID:"+emp1.id);
		System.out.println("Name :"+emp1.name);
		System.out.println("Salary :"+emp1.salary);
		System.out.println("Designation :"+emp1.designation);
	}
}