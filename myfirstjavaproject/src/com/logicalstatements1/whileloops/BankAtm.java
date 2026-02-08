package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class BankAtm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        int amount;

        System.out.println("Welcome to the Bank ATM!");
        System.out.println("Your initial balance is: ₹" + balance);

        System.out.print("\nEnter the withdrawal amount  ");
        amount = sc.nextInt();

        // while loop continues until user enters 0
        while (amount != 0) {
            if (amount % 100 != 0) {
                System.out.println(" Please enter the amount in multiples of 100 only.");
            } else if (amount > balance) {
                System.out.println(" Insufficient balance! Your current balance is ₹" + balance);
            } else {
                balance -= amount;
                System.out.println(" Withdrawal successful! Remaining balance: ₹" + balance);
            }

            System.out.print("\nEnter the withdrawal amount ");
            amount = sc.nextInt();
        }

        System.out.println("\nThank you for using the ATM! Final balance: ₹" + balance);

        sc.close();
    }
}

