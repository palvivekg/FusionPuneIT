package test;

public class ObjectClassDemo {
	
   public static void main(String[] args) {
	
	   Employee emp1 = new Employee(101, "Vivek", 15000);
	   System.out.println("Hash code of emp1 : "+emp1.hashCode());
	   System.out.println("emp1 :"+emp1);
	   
	   Employee emp2 = new Employee(101, "Vivek", 15000);
	   System.out.println("Emp2 :"+emp2);
	   System.out.println("emp1 equals emp2 :"+emp1.equals(emp2));
	   
	   
	   
}

}
