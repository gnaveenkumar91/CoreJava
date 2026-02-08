package com.oops;
//DTO : DATA TRANSFER OBJECT : java object
//POJO : PLAIN OLd JAVA OBJECT
//DATA MODEL
public class Employee {

//	private int eid = 1;
//	private String ename = "ram";
//	private long phone = 9090890L;
//	private double salary = 780000.00;
	private int eid;
	private String ename;
	private long phone;
	private double salary;

//setter methods always the return the void	
//methods should be public
	public void setEid(int eid) {
       this.eid=eid;
	}
	public int getEid() {
		return eid;
	}
	public void setEname(String ename) {
	       this.ename=ename;
		}
	public String getEname() {
		return ename;
	}
	public void setPhone(long phone) {
	       this.phone=phone;
		}
	public long getPhone() {
		return phone;
	}
	public void setSalary(double salary) {
		double bonus=20000.00;
	       this.salary=salary+bonus;
		}
	public double getSalary() {
		return salary;
	}
	
}
