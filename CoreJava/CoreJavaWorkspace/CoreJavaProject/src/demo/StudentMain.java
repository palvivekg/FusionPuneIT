package demo;

public class StudentMain {
public static void main(String[] args) {
	Student student1 = new Student();
	student1.setRollNo(1);
	student1.setName("Vivek");
	student1.setPercent(98.5f);
	
	System.out.println("1st student details :");
	System.out.println("Roll No : "+student1.getRollNo());
	System.out.println("Name :"+student1.getName());
	System.out.println("percent :"+student1.getPercent());
	
	Student student2 = new Student();
	student2.setRollNo(2);
	student2.setName("Akshay");
	student2.setPercent(95.5f);
	
	System.out.println("2nd student details :");
	System.out.println("Roll No : "+student2.getRollNo());
	System.out.println("Name :"+student2.getName());
	System.out.println("percent :"+student2.getPercent());
	
	
}
}
