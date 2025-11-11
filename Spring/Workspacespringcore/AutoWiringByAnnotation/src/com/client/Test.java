package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Student;

public class Test {
	public static void main(String[] args) {
		ApplicationContext applicationContext= new ClassPathXmlApplicationContext("bean.xml");
		Student student=(Student)applicationContext.getBean("st");
		System.out.println(student.getStudentId());
		System.out.println(student.getStudentName());
		System.out.println(student.getAdress().getCity());
		System.out.println(student.getAdress().getState());
		
	}
	
	
	
}
