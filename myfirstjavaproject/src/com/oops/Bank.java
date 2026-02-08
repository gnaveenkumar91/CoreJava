package com.oops;


public class Bank {

	public static void main(String[] args) {
		Bankccount b1=new Bankccount("xyz",222,3000);
		b1.setAccName("naveen");
		b1.setamount(1000.00);
		b1.setAccNo(111);
		System.out.println(b1.getAccName());
		System.out.println(b1.getAccNo());
		System.out.println(b1.getamount());
		
		b1.deposite(1000);
		System.out.println(b1.getamount());
		b1.withdraw(200);
		System.out.println(b1.getamount());

	}

}
