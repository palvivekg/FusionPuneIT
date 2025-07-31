package collection;

import java.util.Comparator;

public class StudentComparator implements Comparator<Student> {

	/*
	 * @Override public int compare(Object obj1, Object obj2) { if(obj1 instanceof
	 * Student && obj2 instanceof Student) { Student s1 = (Student)obj1; Student s2
	 * = (Student)obj2;
	 * 
	 * if(s1.getRollNo() > s2.getRollNo()) { return 1; } else if (s1.getRollNo() <
	 * s2.getRollNo()) { return -1; }
	 * 
	 * return s1.getRollNo() - s2.getRollNo(); // this logic use for int whole value
	 * don't use float value } return 0;
	 * 
	 * }
	 */

	@Override
	public int compare(Student s1, Student s2) {
		
		return s1.getRollNo() - s2.getRollNo();
	}

}
