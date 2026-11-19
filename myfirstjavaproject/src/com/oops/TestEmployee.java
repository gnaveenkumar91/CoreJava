package com.oops;
//we should control the access by using encapsulation
//without knowing  THE EMPLOYEE class we cant change or manipulate the data
public class TestEmployee {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		//modify the data
		//SET THE DATA FROM DATABASE TO JAVA OBJECT 
		// GET THE DATA IN UI
		e1.setEid(18);
		e1.setEname("ramu");
		e1.setPhone(7896666666L);
		e1.setSalary(6789000.00);
		
		//reading the data
		System.out.println(e1.getEid());
		System.out.println(e1.getEname());
		System.out.println(e1.getPhone());
		System.out.println(e1.getSalary());
		// e1.eid=10;
		// private data we cant access outsie of the class
		// Direct Access-->we should stop the data
      // System.out.println(e1.eid);
//		System.out.println(e1.name);
//		System.out.println(e1.phone);
//		System.out.println(e1.salary);

	}

}
