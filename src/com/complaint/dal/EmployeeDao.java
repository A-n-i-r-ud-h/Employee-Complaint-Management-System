package com.complaint.dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

import com.complaint.model.Employee;
import com.complaint.util.ConnectionUtil;

public class EmployeeDao {
	private static Connection con;
	Scanner sc=new Scanner(System.in);
	
	public EmployeeDao() throws ClassNotFoundException {
		con=ConnectionUtil.getDbConnection();
		
	}
	public static ArrayList<Employee> getAllEmployees() throws SQLException{
		ArrayList<Employee> allemp=new ArrayList<Employee>();
		
		String str="Select * from Employee";
		Statement stmt=con.createStatement();
		ResultSet rset=stmt.executeQuery(str);
		
		while(rset.next()) {
			allemp.add(new Employee(rset.getInt("empId"),rset.getString("name"),rset.getString("email"),rset.getString("password"),rset.getString("role")));
		}
		rset.close();
		return allemp;
	}
	public int addnewEmployee(Employee emp) throws SQLException {
		String str1="insert into employee values(?,?,?,?,?)";
		
		PreparedStatement pstmt=con.prepareStatement(str1);
		pstmt.setInt(1, emp.getEmpId());
		pstmt.setString(2, emp.getName());
		pstmt.setString(3, emp.getEmail());
		pstmt.setString(4, emp.getPassword());
		pstmt.setString(5, emp.getRole());
		
		int i =pstmt.executeUpdate();
		return i;
	}
	public int editDetails(int empId,String name,String email,String password) throws SQLException {
		
		String sql="update employee set name=?,email=?,password=? where empId=?";
		
		PreparedStatement pstmt=con.prepareStatement(sql);
		pstmt.setInt(1, empId);
		pstmt.setString(2, name);
		pstmt.setString(3, email);
		pstmt.setString(4, password);
		
		int i =pstmt.executeUpdate();
		return i;
		
	}
	public int deleteEmployee(int empId) throws SQLException {
		String s1="delete employee where empId=?";
		
		PreparedStatement pstmt=con.prepareStatement(s1);
		pstmt.setInt(1,empId);
		
		int i =pstmt.executeUpdate();
		return i;
	}
	public Employee getByempId(int empId) throws SQLException {
		String s2="select * from employee where empId=? ";
		PreparedStatement pstmt=con.prepareStatement(s2);
		ResultSet rset=pstmt.executeQuery();
		while(rset.next()) {
			return new Employee(rset.getInt("empId"),rset.getString("name"),rset.getString("email"),rset.getString("password"),rset.getString("role"));
		
		}
		return null;
	}
	public Employee login(String email,String password,String role) throws SQLException {
		String str1="select * from employee where email=? and password=? and role=?";
		PreparedStatement pstmt=con.prepareStatement(str1);
		pstmt.setString(1, email);
		pstmt.setString(2,password);
		pstmt.setString(3, role);
		
		ResultSet rset = pstmt.executeQuery();
		if(rset.next()) {
			System.out.println("Employee:"+rset.getInt("empId")+rset.getString("name")+rset.getString("role"));
			return new Employee(rset.getInt("empId"),rset.getString("name"),rset.getString("email"),rset.getString("password"),rset.getString("role"));
			
		}else {
			System.out.println("invalid loginid password");
		}
		return null;
		
	}

}
