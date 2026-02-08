package com.oops;
class Student1{
	int sid;
	String sname;
	Address2 add1;
	
	public Student1(int sid, String sname, Address2 add1) {
		this.sid = sid;
		this.sname = sname;
		this.add1 = add1;
	}
	public Student1(Student1 student) {
		this.sid=student.sid;
		this.sname=student.sname;
		//this.add1=student.add1;//shollow copy
		this.add1=new Address2(student.add1);//deep copy
	}
	
	void show() {
		System.out.println("******************");
		System.out.println("sid : " + sid);
		System.out.println("sname : " + sname);
		System.out.println("addreess city : " + add1.city);
		System.out.println("addrees street : " + add1.street);
		
	}
	
}
class Address2{
	String city;
	String street;
	
	public Address2(String city, String street) {
		this.city = city;
		this.street = street;
	}
	public Address2(Address2 add1) {
		this.city=add1.city;
		this.street=add1.street;
		
	}
	
}

public class DeepCopy {
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Address2 add1=new Address2("hyd" , "kphp");
		Student1 s1=new Student1(1,"vamshi",add1);
		s1.show();
		
		Student1 s2=new Student1(s1);
		s2.add1.city="banglore";
		s2.show();
		s1.show();

	}

}
