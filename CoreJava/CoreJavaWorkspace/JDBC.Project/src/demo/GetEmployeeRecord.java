package demo;

import java.sql.Connection;

import java.sql.DriverManager;
//import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;

public class GetEmployeeRecord {
public static void main(String[] args) {
	
	try {
		//load driver class
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded");
		//Establish Connection with database
		String url = "jdbc:mysql://localhost:3306/016_25Batch";
		String username ="root";
		String password ="vivek4545";
		Connection con= DriverManager.getConnection(url, username, password); 
		System.out.println("Connected ");
		
		//sql querry
		//String sql="select * from employee";
		
		//Associate Query with connection
		//Statement st = con.createStatement();
	
		//excute query
		//ResultSet rs = st.executeQuery(sql);
		
		
		
		
	} catch (ClassNotFoundException | SQLException  e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
 }
}

