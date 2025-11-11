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
		String username=req.getParameter("name");//come data in username use parameter
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		
		pw.print ("<h1> The name is "+username+"</h1>");
		pw.println("<a href='servlet2?username="+username+"'>servlet2</a>");//send data in url
		
		
	}
   
	
}
