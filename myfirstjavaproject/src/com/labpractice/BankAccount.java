package com.labpractice;
//constructor chining
public class BankAccount {
	int accountNumber;
	String holderName;
    double balance;
    String accountType;
    BankAccount(){
    	//contructor 4 caaling
    	this(0, "Unknown", 0.0, "Savings");//In Java, a call to another constructor (this(...)) must be the first statement in a constructor.
    	
    	System.out.println("no arg constructors");
    	

    }
    BankAccount(int accountNumber,String holderName ){
    	//contructor 4 caaling
    	this(accountNumber, holderName, 5000.0, "Savings");
    	System.out.println("two paremetirized constructor");
    }
    BankAccount(int accountNumber,String holderName,double balance,String accountType){
    
    	System.out.println("four paremetirized contructor");
    	this.accountNumber=accountNumber;
    	this.holderName=holderName;
    	this.balance=balance;
    	this.accountType=accountType;
    }
    void showAccountDetails(){
    	System.out.println("****************************");
    	System.out.println("showAccountDetail");
    	System.out.println("account number " + accountNumber);
    	System.out.println("holder name " + holderName);
    	System.out.println("balance " + balance);
    	System.out.println("accountTypes " +accountType);
    }

    static public  void main(String[] args) {
		System.out.println("main method started");
		BankAccount b1=new BankAccount();
			b1.showAccountDetails();
		BankAccount b2=new BankAccount(101,"naveen");
		    b2.showAccountDetails();
		    BankAccount b3=new BankAccount(102,"kirn",2500,"current");
			b3.showAccountDetails();
		   
		

	}

}
