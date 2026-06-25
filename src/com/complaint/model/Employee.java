package com.complaint.model;

public class Employee {
	private int empId;
	private String name,email,password,role;
	
	public Employee() {
		System.out.println("");
	}

	public Employee(int empId, String name, String email, String password, String role) {
		super();
		this.empId = empId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "empId=" + empId + ", name=" + name + ", email=" + email + ", password=" + password + ", role="
				+ role ;
	}
	
	
	

}
