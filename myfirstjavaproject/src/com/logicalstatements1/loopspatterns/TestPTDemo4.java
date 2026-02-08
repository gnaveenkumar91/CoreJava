package com.logicalstatements1.loopspatterns;
//* 
//** 
//*** 
//**** 
//***** 
//****** 
//*****
//****
//***
//**
//*
public class TestPTDemo4 {

	 void main() {
		 System.out.println("main metho strted");
		 for(int i=1;i<=6;i++) {
				for(int j=1;j<=i;j++) {
					System.out.print("*");
				}
				System.out.println(" ");
			}
		 for(int i=1;i<6;i++) {
				for(int j=5;j>=i;j--) {
					System.out.print("*");
				}
				System.out.println("");
			}
		

	}

}
