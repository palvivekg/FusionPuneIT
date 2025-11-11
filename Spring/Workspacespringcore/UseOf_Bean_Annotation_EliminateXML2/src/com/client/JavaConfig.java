package com.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.model.Student;

@Configuration
@ComponentScan("com.model")
public class JavaConfig {
	
	
	@Bean
	public Student getStudentBean(){
		return new Student();
	}

}
