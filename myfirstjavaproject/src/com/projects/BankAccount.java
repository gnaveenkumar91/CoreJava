package com.projects;
import java.util.Scanner;

public class BankAccount {
	int accountno;
	String name;
	double balance;
	BankAccount(int accountno,String name,double balance){
		System.out.println("constructor called!!!");
		this.accountno=accountno;
		this.name=name;
		this.balance=balance;
		
	}
	void deposit(double amount) {
		System.out.println("credit the money");
		balance +=amount;//balance=amount+balance
		
	}
	void withdraw(double amount) {
		System.out.println("debited money");
		balance -=amount;//balance=amount-balance
	}
	void show() {
		System.out.println("account number : " +accountno);
		System.out.println("account username : " +name);
		System.out.println("balance of account : " +balance);
	}
	

	public static void main(String[] args) {
		System.out.println("main method started!!");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("***account creation***");
		System.out.println("enter account number");
		int accNo=sc.nextInt();
		
		System.out.println("enter username");
		sc.nextLine();
		String name=sc.nextLine();
		
		System.out.println("enter intial balance");
		double bal=sc.nextDouble();
		
		BankAccount b=new BankAccount(accNo,name,bal);
		 
		System.out.println("*******account details*******");
		b.show();
		 
		 System.out.println("enter deposite amount");
		 double dep=sc.nextDouble();
		 b.deposit(dep);
		 b.show();
		 
		 System.out.println("enter withdraw amount");
		 double with=sc.nextDouble();
		 b.withdraw(with);
		 b.show();
				 
		System.out.println("final balance");
		b.show();
		 
		  
		
		

	}

}
