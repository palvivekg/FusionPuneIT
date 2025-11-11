package demo;

public class Student {
	
	
	
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	int id;
	String name;
	public static void main(String[] args) {
		Student s = new Student();
		s.id=101;
		s.name="vivek";
		System.out.println(s);//call toString 
		System.out.println(s.id);//only get id
		System.out.println(s.name);//only get name
		
		
	}

}
