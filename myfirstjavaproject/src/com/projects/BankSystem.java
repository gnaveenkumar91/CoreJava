package com.projects;

//method overriding--runtime polymorphism

class Account1 {
   int accountNumber;
  String holderName;
   double balance;

  // Constructor
  public Account1(int accountNumber, String holderName, double balance) {
      this.accountNumber = accountNumber;
      this.holderName = holderName;
      this.balance = balance;
  }

  // Method to be overridden
  public void calculateInterest() {
      System.out.println("Interest calculation for generic account");
  }

  public void displayDetails() {
      System.out.println("Account Number: " + accountNumber);
      System.out.println("Account Holder: " + holderName);
      System.out.println("Balance: " + balance);
  }
}

//Savings Account → 5% interest
class SavingsAccount1 extends Account1 {
  private double interestRate = 0.05; // 5%

  public SavingsAccount1(int accountNumber, String holderName, double balance) {
      super(accountNumber, holderName, balance);
  }

  @Override
  public void calculateInterest() {
      double interest = balance * interestRate;
      System.out.println("Savings Account Interest (5%): " + interest);
  }
}

//Current Account → 2% interest or service fee
class CurrentAccount1 extends Account1 {
  private double interestRate = 0.02; // 2%

  public CurrentAccount1(int accountNumber, String holderName, double balance) {
      super(accountNumber, holderName, balance);
  }

  @Override
  public void calculateInterest() {
      double interest = balance * interestRate;
      System.out.println("Current Account Interest (2%): " + interest);
  }
}

public class BankSystem {
  public static void main(String[] args) {
      // Parent reference but child objects
      Account1 acc1 = new SavingsAccount1(101, "Ravi", 50000);
      Account1 acc2 = new CurrentAccount1(102, "Priya", 60000);

      // Display details and calculate interest using runtime polymorphism
      System.out.println("----- Savings Account Details -----");
      acc1.displayDetails();
      acc1.calculateInterest(); // Executes SavingsAccount version

      System.out.println("\n----- Current Account Details -----");
      acc2.displayDetails();
      acc2.calculateInterest(); // Executes CurrentAccount version
  }
}




