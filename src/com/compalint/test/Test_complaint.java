package com.compalint.test;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import com.complaint.dal.ComplaintDao;
import com.complaint.dal.EmployeeDao;
import com.complaint.model.Complaint;
import com.complaint.model.ComplaintCategory;
import com.complaint.model.ComplaintStatus;
import com.complaint.model.Employee;

public class Test_complaint {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Scanner sc=new Scanner(System.in);
		ComplaintDao compDAO=new ComplaintDao();
		EmployeeDao empDAO=new EmployeeDao();
		ArrayList<Complaint> comps;
		
		
		
		System.out.println("Login enter email password role");
		String email=sc.next();
		String password=sc.next();
		String role=sc.next();
		 int choice ;
		Employee emp = empDAO.login(email, password, role);
		if(emp!=null && role.equalsIgnoreCase("EMPLOYEE")) {
			 //int choice ;
		    do {
		        System.out.println("1. Add Complaint");
		        System.out.println("2. View Complaint");
		        System.out.println("0. Exit");

		        choice = sc.nextInt();

		        switch(choice) {

		            case 1:

		                Complaint com = new Complaint();
		                

		                // empId from logged-in user
		                com.setEmpId(emp.getEmpId());

		                sc.nextLine(); // clear buffer

		                System.out.println("Enter Description:");
		                String desc = sc.nextLine();
		                com.setDescription(desc);

		                // Category
		                System.out.println("Select Category:");
		                System.out.println("1. HR_ISSUES");
		                System.out.println("2. PAYROLL_ISSUES");
		                System.out.println("3. IT_SUPPORT");
		                System.out.println("4. WORKPLACE_SAFETY");
		                System.out.println("5. FACILITY_MANAGEMENT");
		                System.out.println("6.LEAVE_AND_ATTENDANCE");
		                System.out.println("7.WORKPLACE_HARASSMENT");
		                System.out.println("8.SYSTEM_ACCESS");
		                System.out.println("9.HARDWARE_PROBLEM");
		                System.out.println("10.OTHER");
		                

		                int ch = sc.nextInt();

		                ComplaintCategory category =
		                        ComplaintCategory.values()[ch - 1];

		                com.setCategory(category);

		                // Status
		                com.setStatus(ComplaintStatus.In_Progress);

		                // Date
		                com.setComplaintDate(new java.sql.Date(System.currentTimeMillis()));

		                // DAO call
		                try {
		                    int i = compDAO.addComplaint(com);
		                    System.out.println("Inserted: " + i);
		                } catch (SQLException e) {
		                    e.printStackTrace();
		                }

		                break;
		            case 2:System.out.println("enter youe emp id");
		                   int id=sc.nextInt();
		                   ArrayList<Complaint>comp=compDAO.getById(id);
		                   for(Complaint c:comp) {
		                	   System.out.println(c);
		                   }
		                  // System.out.println(comps);
		                   
		            	break;
		            

		            case 0:
		                System.out.println("Exiting...");
		                break;

		            default:
		                System.out.println("Invalid choice");
		        }

		    } while(choice != 0);
		
		}else if(emp!=null && role.equalsIgnoreCase("Manager")) {
			System.out.println("1)show all complaints 2)update status 3)delete status ");
			do {
			System.out.println(" Enter choice:");
			choice=sc.nextInt();
			switch(choice) {
			case 1:System.out.println("All complaints");
			      comps=compDAO.getAllComplaints();
			      System.out.println(comps);
				break;
			case 2:System.out.println("Updated Complaint Status");

		    System.out.println("Enter Complaint ID:");
		    int cid = sc.nextInt();

		    System.out.println("Select Status:");
		    System.out.println("1. PENDING");
		    System.out.println("2. IN_PROGRESS");
		    System.out.println("3. COMPLETED");

		    int stChoice = sc.nextInt();

		    ComplaintStatus status =
		            ComplaintStatus.values()[stChoice - 1];

		    sc.nextLine(); // clear buffer

		    System.out.println("Enter Resolution Notes:");
		    String notes = sc.nextLine();

		    try {
		        int i = compDAO.updateComplaintStatus(cid, notes,status);
		        System.out.println("Updated rows: " + i);
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    break;
			case 3:System.out.println("enter complaint id to delete ");
			       int i=sc.nextInt();
			       compDAO.deleteComplaint(i);
			       System.out.println("deleted");
				break;
			
				
			}
			}while(choice!=0);
			
			
		}else {
			//System.out.println("Invalid login");
		}
		
		
	}
		
		
	

	
	}



