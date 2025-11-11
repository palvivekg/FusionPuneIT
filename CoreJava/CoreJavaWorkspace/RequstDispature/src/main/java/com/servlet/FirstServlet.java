package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")

public class FirstServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		
		//hard coded email and password
		String originalEmail = "vivek@gmail.com";
		String originalPassword = "vivek123";
		
		
		//user data
		String email= req.getParameter("email");
		String password = req.getParameter("password");
		
		RequestDispatcher rd ;
		
		//valid credentials
		if (email.equals(originalEmail) && password.equals(originalPassword)) {//if user email id and your original email id tru then same requst send second servlet
			//servlet2
			//rd=req.getRequestDispatcher("/servlet2");//requst dispatch servlet2
			//rd.forward(req, resp); // call forward method then requst go servlet2
			resp.sendRedirect("servlet2");
			
		}
		else {
			//include
			pw.println("<h1> Invalid credential <h1>");//if credential invalid then pass message invalid credential
			rd=req.getRequestDispatcher("/index.html");//who requst again pass index.html
			rd.include(req, resp);//call input 
		}
		
	}

	
}
