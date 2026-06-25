package com.complaint.model;
import com.complaint.model.*;
import java.sql.Date;

public class Complaint {
	private int complaint_id;
	private int empId;
	
	
	private String description,resolution_notes;
	private ComplaintCategory category;
	private ComplaintStatus status;
	private java.sql.Date complaint_date;
	
	
	public Complaint() {
		System.out.println("");
	}
	public Complaint(int empId,String description,String resolution_notes,ComplaintCategory category,ComplaintStatus status,Date complaint_date) {
		super();
		//this.complaint_id=complaint_id;
		this.empId=empId;
		this.description=description;
		this.resolution_notes=resolution_notes;
		this.status=status;
		this.complaint_date=complaint_date;
		this.category=category;
		
		
		
	}
	public ComplaintCategory getCategory() {
		return category;
	}
	public void setCategory(ComplaintCategory category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getComplaintDate() {
		return complaint_date;
	}
	public void setComplaintDate(Date complaint_date) {
		this.complaint_date = complaint_date;
	}
	public int getComplaint_id() {
		return complaint_id;
	}
	public String getResolution_notes() {
		return resolution_notes;
	}
	
	public ComplaintStatus getStatus() {
		return status;
	}
	public void setStatus(ComplaintStatus status) {
		this.status = status;
	}
	public int getEmpId() {
		return empId;
	}
	@Override
	public String toString() {
		return "Complaint [complaint_id=" + complaint_id + ", empId=" + empId + ", description=" + description
				+ ", resolution_notes=" + resolution_notes + ", category=" + category + ", status=" + status
				+ ", complaint_date=" + complaint_date + "]";
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}

	}
	


