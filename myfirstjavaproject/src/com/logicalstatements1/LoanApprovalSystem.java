package com.logicalstatements1;

import java.util.Scanner;

//nested if else
public class LoanApprovalSystem {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter monthly salary : ");
		double sal=sc.nextDouble();
		
		System.out.println("enter credit score : ");
		double credit=sc.nextDouble();
		if (sal >= 50000) {
           
            if (credit >= 750) {
                System.out.println("Direct loan approved ");
            } else if (credit >= 650 && credit <= 749) {
                System.out.println("Loan approved but requires guarantor");
            } else {
                System.out.println("Loan rejected  (low credit score)");
            }

        } else if (sal >= 30000 && sal <= 49999) {
           
            if (credit >= 800) {
                System.out.println("Loan approved upto 2,00,000");
            } else {
                System.out.println("Loan rejected  credit score too low");
            }

        } else {
            // Salary < 30,000
            System.out.println("Loan rejected  salary too low");
        }


	}

}
