package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Company;
import com.model.Employee;

public class Test {
public static void main(String[] args) {
	ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
	Employee employee=(Employee)applicationContext.getBean("emp");//emp because company object inside employee object
	
	System.out.println(employee.getEmployeeId());
	System.out.println(employee.getEmployeename());
	System.out.println(employee.getCompany().getCompanyId());
	System.out.println(employee.getCompany().getCompanyName());
}
}
