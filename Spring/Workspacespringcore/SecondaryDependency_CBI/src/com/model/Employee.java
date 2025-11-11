package com.model;

public class Employee {
	private int employeeId;
	private String employeename;
	private Company company;
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeename() {
		return employeename;
	}
	public void setEmployeename(String employeename) {
		this.employeename = employeename;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public Employee(int employeeId, String employeename, Company company) {
		super();
		this.employeeId = employeeId;
		this.employeename = employeename;
		this.company = company;
	}
	
	

}
