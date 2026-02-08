package com.projects;

import java.util.Scanner;

//inheritence
//child or sub or derived 
public class PersonalLoan extends LoanImpl {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) throws Exception {
		System.out.println("main method started");
		System.out.println("welcome to personal loan");
        
		PersonalLoan pl = new PersonalLoan();
		double salary = pl.getCustomerSal();
		int cibil = pl.getCibilScore();
		boolean isValidCust=pl.isAdharAndPanDetails();

		if (salary >= 800000.00 && cibil >= 750 && isValidCust) {
			System.out.println("congratulations your loan approved !!");
			System.out.println("the current ROI Of PL is : " + pl.getROI());
			System.out.println("can you enter your address details : ");
			String address = pl.getAddressDetails();

			System.out.println("your enter address details are : " + "\n" + address);
		} else {
			System.out.println("sorry for the inconvience caused,your loan got rejected");
			System.out.println("try your luck next time !! thanks for your time");
		}

	}

}
