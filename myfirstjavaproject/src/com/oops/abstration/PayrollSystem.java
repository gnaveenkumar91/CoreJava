package com.oops.abstration;

public class PayrollSystem {

	public static void main(String[] args) {
		Employee e=new FullTimeEmployee("naveen",89,9000);
		Employee e1=new PartTimeEmployee("idk",99,2,800);
		e.display();
		e.calculateSalary();
		e1.display();
		e1.calculateSalary();

	}

}
