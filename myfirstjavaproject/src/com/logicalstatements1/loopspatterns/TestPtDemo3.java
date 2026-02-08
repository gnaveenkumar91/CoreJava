package com.logicalstatements1.loopspatterns;
//******
//*****
//****
//***
//**
//*

import java.util.Scanner;

public class TestPtDemo3 {

	void main() {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print("*");
			}
			System.out.println("");
		}
		

	}

}
