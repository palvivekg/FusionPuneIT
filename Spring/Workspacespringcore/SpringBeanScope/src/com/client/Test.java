package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Employee;

public class Test {
	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
		Employee s1=(Employee)applicationContext.getBean("e");//get object
		Employee s2=(Employee)applicationContext.getBean("e");
		
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
	}

}
