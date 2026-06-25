package com.complaint.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtil {
	public static Connection getDbConnection() throws ClassNotFoundException {
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("Driver loader");
	
	try {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/company", "root","Ani@1604");
		System.out.println("db connected");
		return con;
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
	return null;
	

}

}
