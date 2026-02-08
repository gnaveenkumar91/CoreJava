package com.projects;

//Base class
class Account {
 int accountNumber;
 double balance;

 // Default constructor (dummy values)
 Account() {
     this(0, 0.0);  // Calls parameterized constructor in the same class
     System.out.println("Default Account constructor called");
 }

 // Parameterized constructor
 Account(int accountNumber, double balance) {
     this.accountNumber = accountNumber;
     this.balance = balance;
     System.out.println("Parameterized Account constructor called");
 }
}

//Subclass
class SavingsAccount extends Account {
 double interestRate;

 // Default constructor (dummy values)
 SavingsAccount() {
	
     //this(0, 0.0, 0.0);  // Calls its own parameterized constructor
     System.out.println("Default SavingsAccount constructor called");
 }

 // Parameterized constructor
 SavingsAccount(int accountNumber, double balance, double interestRate) {
     super(accountNumber, balance);   // Calls parent Account constructor
     this.interestRate = interestRate;
     System.out.println("Parameterized SavingsAccount constructor called");
 }
}

//Test class
public class BankTest {
 public static void main(String[] args) {
     System.out.println("----Creating default SavingsAccount----");
     SavingsAccount s1 = new SavingsAccount();

     System.out.println("\n----Creating parameterized SavingsAccount----");
     SavingsAccount s2 = new SavingsAccount(101, 5000.0, 4.5);

     System.out.println("\nAccount No: " + s2.accountNumber +
                        ", Balance: " + s2.balance +
                        ", Interest Rate: " + s2.interestRate);
 }
}
