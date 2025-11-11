package com.model;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private int studentId;
private String studentName;
@Autowired

private Adress adress;//secondary dependency

public int getStudentId() {
	return studentId;
}

public void setStudentId(int studentId) {
	this.studentId = studentId;
}

public String getStudentName() {
	return studentName;
}

public void setStudentName(String studentName) {
	this.studentName = studentName;
}

public Adress getAdress() {
	return adress;
}

public void setAdress(Adress adress) {
	this.adress = adress;
}




}
