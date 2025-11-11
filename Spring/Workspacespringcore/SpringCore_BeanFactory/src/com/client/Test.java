package com.client;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.model.Student;

public class Test {
	public static void main(String[] args) {
		//object resource
		Resource resource = new ClassPathResource("bean.xml");//meta data provide inside resouece
		BeanFactory beanfactory = new XmlBeanFactory(resource);//information provide by resource
		Student student = (Student) beanfactory.getBean("st");
		System.out.println(student);
		
		
	}

}
