package com.languagefundamentals;

class Employee{
	int eid=1;
	String ename="uday";
	double salary=10000.00;
	Address address=new Address();
	
}
class Address{
	int flatno=123;
	String plot="bc";
	String city="xyz";
	String street="mno";
	long pin=2345;
	
}
//driver class
public class TestDataTypes3 {

	public static void main(String[] args) {
		Employee e=new Employee();
		System.out.println("emp  details");
		System.out.println(e.eid);
		System.out.println(e.salary);
		System.out.println(e.ename);
		
		System.out.println("**address  of emp***");
		System.out.println(e.address);
		System.out.println(e.address.plot);
		System.out.println(e.address.city);
		System.out.println(e.address.pin);
		
		

	}

}
