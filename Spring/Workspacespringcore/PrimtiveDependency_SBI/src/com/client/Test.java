package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Employee;

public class Test {
public static void main(String[] args) {
	ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
	Employee employee =(Employee)applicationContext.getBean("e");//make bean and values go to inside bean
	
	System.out.println(employee.getId()+" "+employee.getName()+" "+employee.getCity());//get value
	
}
}
