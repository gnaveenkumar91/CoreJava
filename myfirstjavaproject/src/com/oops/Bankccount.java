package com.oops;

public class Bankccount {
	private String AccName;
	private int AccNo;
	private double amount;
	public Bankccount(String AccName,int AccNo,double amount) {
		this.AccName=AccName;
		this.AccNo=AccNo;
		this.amount=amount;
		 System.out.println("Constructor called! Account created.");
	}

	public void setAccName(String AccName) {
		this.AccName = AccName;

	}

	public void setAccNo(int AccNo) {
		this.AccNo = AccNo;

	}

	public void setamount(double amount) {
		this.amount = amount;

	}

	public String getAccName() {
		return AccName;
	}

	public int getAccNo() {
		return AccNo;
	}

	public double getamount() {
		return amount;
	}

	public void deposite(double a) {
        if(amount>0) {
        	amount=amount+a;
        	
        	System.out.println("deposite succesufully");
        }
        else {
        	System.out.println("insufficent balance or inavalid");
        }
	}
	public void withdraw(double a) {
		if(amount > 0 && amount >=a  ) {
			amount=amount-a;
			System.out.println("withraw suucess");
		}
		else {
			System.out.println("insufficient");
		}
	}
}
