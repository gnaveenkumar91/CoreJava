package com.stringhandling;

import java.util.Scanner;
import java.util.regex.Pattern;

public class TestStrDemo30 {
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		if(isAdharValidated() && isPANValidated() && isPhone()) {
			System.out.println("You are authenticated Successfully");
		}else {
			System.out.println("Something went wrong with kyc");
		}

	}
	static boolean isPhone() {
		System.out.println("enter phone number : ");
		String phone=sc.next();
		return Pattern.matches("^[6-9]{1}[0-9]{9}$", phone);
	}
	
	static boolean isAdharValidated() {
		System.out.println("Enter your ADHAR number");
		String aadhar=sc.next();
		return Pattern.matches("^[0-9]{12}$", aadhar);
		
	}
	static boolean  isPANValidated() {
		System.out.println("Enter your PAN number");
		String pan=sc.next();
		return Pattern.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$", pan);
		
	}

}
