package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/servlet2")
public class SecondServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int sum = (int)req.getAttribute("s");
		
		String firstNumber=req.getParameter("firstNumber");//get it out data from requst
		String secondNumber=req.getParameter("secondNumber");

		//extract the number from the the string
		int n1=Integer.parseInt(firstNumber);
		int n2=Integer.parseInt(secondNumber);
				
				//multiplication
				int multi = n1*n2;
				
				//display this to user
				resp.setContentType("text/html");
				PrintWriter pw = resp.getWriter();
				
				pw.print("<h1> The sum is "+sum+ "and Multiplication is"+multi+"</h1>");
		
	}
}
