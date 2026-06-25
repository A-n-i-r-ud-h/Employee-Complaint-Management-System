package com.complaint.model;

public class Manager extends Employee{
	private String department;
	
	public Manager() {
		System.out.println("");
	}

	public Manager(int empId,String name,String email,String password,String role,String department) {
		super(empId,name,email,password,role);
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Manager department=" + department;
	}
	
	

}
