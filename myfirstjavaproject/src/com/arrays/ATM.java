package com.arrays;

import java.util.Scanner;

public class ATM {
	String accountHolderName;
	int accountNumber;
     public ATM(String accountHolderName, int accountNumber) {
	
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ATM a1=new ATM("naveen",1);
		a1.show();
		
		
	
		

	}
	void show() {
		System.out.println("accountName " + accountHolderName);
		System.out.println("accountNumber "+ accountNumber);
	}

}
