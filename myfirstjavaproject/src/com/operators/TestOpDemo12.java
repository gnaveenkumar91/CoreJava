package com.operators;

import java.util.Scanner;

public class TestOpDemo12 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ur age : ");
		int age=sc.nextInt();
		String eligibility="";//string values
		
		System.out.println("enter country naame");
		String nationality=sc.next();
		eligibility=(age>=18 && nationality.equals("india"))?"yes":"no";
		
		System.out.println("eligible or not? : " + eligibility);
		
	}

}
