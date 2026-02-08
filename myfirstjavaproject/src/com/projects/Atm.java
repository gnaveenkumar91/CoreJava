package com.projects;

import java.util.Scanner;

public class Atm {
	static int pin;
	static int balance;
	static Scanner sc = new Scanner(System.in);

	Atm(int pin, int balance) {
		this.pin = pin;
		this.balance = balance;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Atm atm = new Atm(111, 9000);

		System.out.println("Enter userPin");
		int userPin = sc.nextInt();

		if (userPin != atm.pin) {
			System.out.println("Invalid PIn");
			return;

		}
		System.out.println("Login successfull");

		while (true) {
			System.out.println("welcome to ATM Menu");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposite Balance");
			System.out.println("3. Withdraw Balance");
			System.out.println("4. Change Pin Number");
			System.out.println("5.Exit");

			System.out.println("Enter your Choice");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				checkBalance();
				return;

			case 3:
				deposite();
				return;
			case 2:
				withdraw();
				return;
			case 4:
				changePin();
				return;
			case 5:
				System.out.println("Thank You & Visite Again!!");
				return;
			default:
				System.out.println("Inavalid choice");
				break;
			}

		}

	}

	static void checkBalance() {
		System.out.println("current BankBalance " + balance);
	}

	static void deposite() {
		System.out.print("Enter amount to deposit: ");
		int amount = sc.nextInt();
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Deposite Succesufull " + balance);
		} else {
			System.out.println("inavalid amount");
		}

	}

	static void withdraw() {
		System.out.println("Enter amount to withdraw");
		int amount = sc.nextInt();
		if (amount <= balance && amount > 0) {
			balance = balance - amount;
			System.out.println("withdraw successfully and Collect Your Cash " + balance);
		} else {
			System.out.println("Insuffiesient Balance");
		}
	}

	static void changePin() {
		System.out.println("enter New Pin");
		int newPin = sc.nextInt();
		pin = newPin;
		System.out.println("Pin changed SuccesFully " + pin);

	}

}
