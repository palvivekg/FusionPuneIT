package com.model;

public class Company {
	private int companyId;
	private String companyName;
	
	private Employee employee;
	private Department department;
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public Company(int companyId, String companyName, Employee employee, Department department) {
		super();
		this.companyId = companyId;
		this.companyName = companyName;
		this.employee = employee;
		this.department = department;
	}
	
	
	

}
