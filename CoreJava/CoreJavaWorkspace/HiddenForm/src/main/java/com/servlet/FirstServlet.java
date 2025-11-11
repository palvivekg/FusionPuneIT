package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/servlet1")
public class FirstServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//get the data
	String username=req.getParameter("name");
	resp.setContentType("text/html");
	PrintWriter pw = resp.getWriter();
	pw.println("servlet 1 loaded");
	pw.print("The name is "+username);
	
	pw.print("<form action='servlet2' method'post'><input type='hidden' name='username' value='"+username+"'><br><button type='submit'>button</button></form>");
	}
	
	

}
