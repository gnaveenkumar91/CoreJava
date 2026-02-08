//method can return premitive and object data types
package com.languagefundamentalsmethods;
class Employee{
	int eid;
	String ename;
	Address address;
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", address=" + address + "]";
	}
	
	
}
class Address{
	String city;
	String street;
	@Override
	public String toString() {
		return "Address [city=" + city + ", street=" + street + "]";
	}
	
}
public class TestDemo9 {
	//even though the method return type is int,we return char values
	static int method1() {
		char c='A';
		return c;
	}
	//even though we can store int values in char
	//but if the method return type is char,we can not return int values directly
	//we can return int values with type casting
	static char method2() {
		int a=65;
		return (char) a;
	}
	//method can return the objects
	//method can take the object as a argument
    static Employee getEmployeeDetails(Address add) {
    	Employee e=new Employee();
    	e.eid=123;
    	e.ename="naveen";
    	e.address=add;
    	
    	return e;
    }
	public static void main(String[] args) {
		System.out.println("main method");
		int value =method1();
		System.out.println("a value" + value);
		System.out.println("char value " + method2());
		System.out.println("****************");
		Address address=new Address();
		address.city="hyd";
		address.street="jntu";
		
		//call by reference
		Employee emp=getEmployeeDetails(address);
		System.out.println(emp);

	}

}
