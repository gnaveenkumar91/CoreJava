package com.labpractice;


public class Calculator {
	String CustomerName;
	double Units;
	static String CompanyName="abcd";
	static double TotalUnits=80;
	static double TotalRevenue;

	static double cost=10;
	public static void main(String[] args) {
		

		Calculator ca = new Calculator();
		ca.CustomerName="Dhoni";
		ca.Units=50;
		ca.setData();
		ca.generateBill();
	}
	
	public void setData() {
		System.out.println("Customer Name is : "+CustomerName);
		System.out.println("Units IS : "+Units);
	}
	 public void generateBill() {
		double amount=Units*cost;
		double tax=(amount*20)/100;
		
		double totalamount=amount+tax;
		TotalRevenue=totalamount;
		
		
		System.out.println("*******************");
		System.out.println(CompanyName);
		System.out.println("amount is : "+amount);
		System.out.println("Tax is : "+tax);
		System.out.println("total amount is : "+totalamount);
	}

}
