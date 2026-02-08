package com.operators;
import java.util.Scanner;
//arithemetic operators 
public class TestOpDemo1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a= sc.nextInt();
		
		System.out.println("enter b number");
		int b= sc.nextInt();
		//BODMAS
		//System.out.println("Addition of two numbers" + a+b );//1020
		System.out.println("Addition of two numbers" + (a+b) );
		//System.out.println("difference of two numbers" + a-b );//The operator - is undefined for the argument type(s) String, int
		System.out.println("difference of two numbers" + (b-a) );
		System.out.println("multiplication of two numbers" + a*b );
		System.out.println("remainder of two numbers" + a % b );
		System.out.println("quetient of two numbers" + a / b );
		
	}

}
