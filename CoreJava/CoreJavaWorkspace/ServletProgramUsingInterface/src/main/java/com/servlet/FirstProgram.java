package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstProgram implements Servlet {
	ServletConfig con; // instance variable
	
	@Override
	public void init(ServletConfig cfg) throws ServletException {
		System.out.println("Init method get called");
		this.con = cfg;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("Service method get called");
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.println("First servlet loaded");
		
		System.out.println(getServletInfo()); //print console because printing state
		System.out.println(getServletConfig());
	}

	@Override
	public void destroy() {
		System.out.println("destroy method get called");
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return con;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return "get ServletInfo method get called ";
	}

	

}
