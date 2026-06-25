package com.complaint.dal;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.Date;
import java.util.Scanner;

import javax.net.ssl.SSLEngineResult.Status;

import com.complaint.model.Complaint;
import com.complaint.model.ComplaintCategory;
import com.complaint.model.ComplaintStatus;
import com.complaint.util.ConnectionUtil;
import com.complaint.util.*;

public class ComplaintDao {
	private Connection con;
	private Date dat;
	Scanner sc=new Scanner(System.in);

	
	public ComplaintDao() throws ClassNotFoundException {
		con=ConnectionUtil.getDbConnection();
	}
	
		public ArrayList<Complaint> getAllComplaints() throws SQLException{
		ArrayList<Complaint> allComps=new ArrayList<Complaint>();
		
		
		
		String sql="Select * from Complaint";
		
		Statement stmt=con.createStatement();
		ResultSet rset=stmt.executeQuery(sql);
		
		while(rset.next()) {
			String categoryStr = rset.getString("category");
	        ComplaintCategory category = 
			        ComplaintCategory.valueOf(categoryStr);
	        
			String str = rset.getString("status");
			ComplaintStatus status=ComplaintStatus.valueOf(str);
			allComps.add(new Complaint(rset.getInt("empId"),rset.getString("description"),rset.getString("resolution_notes"),category,status,rset.getDate("complaint_date")));
		}
		rset.close();
		return allComps;
		}
		
		
		public int addComplaint(Complaint com) throws SQLException {
			String d1 ="";
			String sql1="insert into complaint values(?,?,?,?,?,?,?)";
			PreparedStatement pstmt=con.prepareStatement(sql1);
			pstmt.setInt(1, 0);
			pstmt.setInt(2, com.getEmpId());
			pstmt.setString(3, com.getCategory().name());
			pstmt.setString(4, com.getDescription());
			pstmt.setDate(5, com.getComplaintDate());
			pstmt.setString(6, com.getStatus().name());
			pstmt.setString(7, com.getResolution_notes());
			
			
			
			
			
			int i = pstmt.executeUpdate();
			return i;
			
		}
		public int updateComplaintStatus(int complaintId,String resolution_notes,ComplaintStatus status) throws SQLException {
			String sql2="update complaint set status=? , resolution_notes=? where complaintId=?";
			
			PreparedStatement pstmt=con.prepareStatement(sql2);
			
			pstmt.setString(1,status.name());
			pstmt.setString(2, resolution_notes);
			pstmt.setInt(3, complaintId);
			
			int i =pstmt.executeUpdate();
			return i;
			
		}
		public int deleteComplaint(int complaintId) throws SQLException {
			String sqlstr="delete from complaint where complaintId=?";
			PreparedStatement pstmt=con.prepareStatement(sqlstr);
			pstmt.setInt(1,complaintId);
			
			int i = pstmt.executeUpdate();
			return i;
			
			
		}
		public ArrayList<Complaint>  getById(int empId) throws SQLException {
			ArrayList<Complaint> list=new ArrayList<Complaint>();
			String sql="select * from complaint where empId=?";
			
			PreparedStatement pstmt=con.prepareStatement(sql);
			pstmt.setInt(1, empId);
			ResultSet rset=pstmt.executeQuery();
			
			
			while(rset.next()) {
				String categoryStr = rset.getString("category");
				ComplaintCategory category = 
				        ComplaintCategory.valueOf(categoryStr);
				String str = rset.getString("status");
				ComplaintStatus status=ComplaintStatus.valueOf(str);
				Complaint com=new Complaint(rset.getInt("empId"),rset.getString("description"),rset.getString("resolution_notes"),category,status,rset.getDate("complaint_date"));
				list.add(com);
			}
			
			
			return list;
			
			
		}
}
