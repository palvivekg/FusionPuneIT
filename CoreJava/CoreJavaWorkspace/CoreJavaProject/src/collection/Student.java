package collection;

public class Student implements Comparable<Student> {
private int rollNo;
private String name;
private float percentage;


public Student () {
	
}


public Student(int rollNo, String name, float percentage) {
	super();
	this.rollNo = rollNo;
	this.name = name;
	this.percentage = percentage;
}


public int getRollNo() {
	return rollNo;
}


public void setRollNo(int rollNo) {
	this.rollNo = rollNo;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


public float getPercentage() {
	return percentage;
}


public void setPercentage(float percentage) {
	this.percentage = percentage;
}


@Override
public String toString() {
	return "Student [rollNo=" + rollNo + ", name=" + name + ", percentage=" + percentage + "]";
}


//@Override
//public int compareTo(Object obj) {
//	if(obj instanceof Student) {
//		Student s = (Student)obj;
//	
//	if(this.rollNo > s.rollNo) {
//		return 1;
//	}
//	else if (this.rollNo < s.rollNo)
//		return -1;
//	}
//	return 0;
/*
 * if(obj instanceof Student) { Student s = (Student)obj; return
 * this.name.compareTo(s.name);
 * 
 * } return 0; }
 */


@Override
public int compareTo(Student s) {
	
	 return this.name.compareTo(s.name);
}

}
