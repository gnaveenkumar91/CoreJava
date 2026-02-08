package com.projects;

import java.util.Scanner;
//utility class or parent or super or base
public class LoanImpl implements Loan {
	static Scanner sc = new Scanner(System.in);

	public String getAddressDetails() {
		String address = "";
		System.out.println("enter you flat name : ");
		String flat = sc.next();
		System.out.println("enter you plot details : ");
		String plot = sc.next();
		System.out.println("enter you street name : ");
		String street = sc.next();
		System.out.println("enter you city : ");
		String city = sc.next();
		System.out.println("enter you PIN : ");
		long pin = sc.nextLong();

		address = "Flat: " + flat + "\nPlot: " + plot + "\nStreet: " + street + "\nCity: " + city + "\nPIN: " + pin;
        return address;
	}
   
	public boolean isAdharAndPanDetails() {
		System.out.println("enter your adhar number : ");
		String aadhar = sc.next();

		if (!aadhar.matches("\\d{12}")) {
			System.out.println("invalid adhar number! its must contain 12 digits");
			return false;

		}
		System.out.println("enter your pan number : ");
		String pan = sc.next();

		// 5 letters+4 digits+ 1 letter(ABCDE1234F)
		if (!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
		    System.out.println("Invalid PAN! Format should be ABCDE1234F");
		    return false;
		}

		System.out.println("adhar and pan details are valid");
		return true;
	}

	public Number getROI() throws Exception{
		return 9.5;
	}

	public int getCibilScore() {
		System.out.println("Enter your  cibil info : ");
		int cibil = sc.nextInt();
		return cibil;

	}

	public double getCustomerSal() {
		System.out.println("Enter your salary ");
		double salary = sc.nextDouble();
		return salary;
	}


	
}
