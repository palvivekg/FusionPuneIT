package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/servlet1")
public class FirstServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//get the parameterfrom the form
		String firstNumber= req.getParameter("firstNumber");
		String secondNumber = req.getParameter("secondNumber");
		
		//extract the number from the the string
		int n1=Integer.parseInt(firstNumber);
		int n2=Integer.parseInt(secondNumber);
		
		int sum = n1+n2;
		
		req.setAttribute("s", sum);//data transfer
		
		RequestDispatcher rd = req.getRequestDispatcher("/servlet2");//requst forword servlet2
		rd.forward(req, resp);
	}
	
	

}
