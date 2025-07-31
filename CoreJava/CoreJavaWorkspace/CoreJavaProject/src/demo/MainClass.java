package demo;

public class MainClass {
public static void main(String[] args) {
	Person person = new Person();
	person.setName("Vivek");
	person.setAdress("pune");
	person.setDob("5th june");
	person.setContactNo(6202234867L);
	
	System.out.println("person details :");
	System.out.println("Name :"+person.getName());
	System.out.println("Adress :"+person.getAdress());
	System.out.println("Dob:"+person.getDob());
	System.out.println("ContactNo :"+person.getContactNo());
	
	System.out.println("-----------------------------------------------");
	
	Employee emp = new Employee();
	
	  emp.setId(101); 
	  emp.setName("vivek");
	  emp.setAdress("pune");
	  emp.setContactNo(6202234867L);
	  emp.setDob("19th june");
	  emp.setSalary(15000.00F); 
	  emp.setDesignation("Java trainer");
	 
	
	System.out.println("Employee details");
	System.out.println("Id :"+emp.getId());
	System.out.println("Neme :"+emp.getName());
	System.out.println("Adress :"+emp.getAdress());
	System.out.println("ContactNo :"+emp.getContactNo());
	System.out.println("Date of Birth :"+emp.getDob());
	System.out.println("salary :"+emp.getSalary());
	System.out.println("Designation :"+emp.getDesignation());
	
			
	System.out.println("-----------------------------------------------");
	
	Manager manager = new Manager();
	manager.setId(101);
	manager.setName("Vivek");
	manager.setDob("24 june");
	manager.setAdress("pune");
	manager.setContactNo(6202234867L);
	manager.setSalary(200000.00F);
	manager.setDesignation("General manager");
	manager.setProjectId(1001);
	manager.setProjectName("HRMS");
	
	System.out.println("Manager Details :");
	System.out.println("Id :"+manager.getId());
	System.out.println("Name :"+manager.getName());
	System.out.println("Date of Birth :"+manager.getDob());
	System.out.println("Adress :"+manager.getAdress());
	System.out.println("ContactNo :"+manager.getContactNo());
	System.out.println("Salary :"+manager.getSalary());
	System.out.println("Designation :"+manager.getDesignation());
	System.out.println("Projectid :"+manager.getProjectId());
	System.out.println("project name :"+manager.getProjectName());
	
}
}
