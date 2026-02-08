package com.oops;
class Employee1 implements Cloneable{
	int eid;
	String name;
	double esal;
	
	Address1 address;
	
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}


	public Employee1(int eid,String name, double esal, Address1 address) {
		this.eid = eid;
		this.name=name;
		this.esal = esal;
		this.address = address;
	}
	
	
}
class Address1{
	String city;
	String street;
	
	public Address1(String city, String street) {
		this.city = city;
		this.street = street;
	}
	
	
}

public class ShallowCopy3 {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address1 add1=new Address1("vij","rampur");
		Employee1 e1=new Employee1(1,"nani",10000.0,add1);
		System.out.println("before updateeeeee");
		System.out.println(e1.eid);
		System.out.println(e1.name);
		System.out.println(e1.esal);
		System.out.println(e1.address.city);
		System.out.println(e1.address.street);
		System.out.println("***************");
		Employee1 e2=(Employee1) e1.clone();//shallow copy
		
		System.out.println(e1.esal);
		System.out.println(e1.address.city);
		System.out.println("**************");
		System.out.println("after updateeeeeeee");
		e2.address.city="hyderabad";
		
		System.out.println(e1.address.city);
		System.out.println(e2.address.city);
		

	}

}
