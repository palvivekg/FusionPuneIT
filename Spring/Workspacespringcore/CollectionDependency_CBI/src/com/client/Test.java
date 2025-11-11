package com.client;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Student;

public class Test {
	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
		Student student=(Student)applicationContext.getBean("st");
		
		List<Integer> listofmarks = student.getMarks();
		listofmarks.forEach(System.out::println);
		
		Set<String> setosubject = student.getSubject();
		setosubject.forEach(System.out::println);
		
		Map<Integer, String> mapofdepartment = student.getDepartment();
		mapofdepartment.entrySet().forEach(System.out::println);
		
	}

}
