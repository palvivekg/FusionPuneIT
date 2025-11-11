package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import com.model.Company;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
		Company c=(Company)applicationContext.getBean("company");
		System.out.println(c.getCompanyId());
		System.out.println(c.getCompanyName());
		System.out.println(c.getEmployee().getEmployeeId());
		System.out.println(c.getEmployee().getEmployeeName());
		System.out.println(c.getDepartment().getDeptId());
		System.out.println(c.getDepartment().getDeptName());
	}

}
