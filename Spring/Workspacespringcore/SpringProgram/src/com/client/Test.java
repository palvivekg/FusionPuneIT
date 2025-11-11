package com.client;

import java.util.List;
import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Student;

public class Test {
	
	public static void main(String[] args) {
		
	
	ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
	Student student=(Student)applicationContext.getBean("st");
	List<String> listofcourse = student.getCourse();
	listofcourse.forEach(System.out::println);
	

}
	}
