package com.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	private List<Integer> marks ;
	private Set<String> subject;
	private Map<Integer, String> department;
	
	public List<Integer> getMarks() {
		return marks;
	}
	public void setMarks(List<Integer> marks) {
		this.marks = marks;
	}
	public Set<String> getSubject() {
		return subject;
	}
	public void setSubject(Set<String> subject) {
		this.subject = subject;
	}
	public Map<Integer, String> getDepartment() {
		return department;
	}
	public void setDepartment(Map<Integer, String> department) {
		this.department = department;
	}
	public Student(List<Integer> marks, Set<String> subject, Map<Integer, String> department) {
		super();
		this.marks = marks;
		this.subject = subject;
		this.department = department;
	}
	
	
	

}
