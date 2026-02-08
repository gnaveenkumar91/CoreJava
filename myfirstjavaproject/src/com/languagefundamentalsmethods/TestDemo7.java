package com.languagefundamentalsmethods;
import java.util.Scanner;
//return type+no argment

public class TestDemo7 {
	
    static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("main method startde!");
		double add=addition();
		double sub=substraction();
		System.out.println(add*sub);
		

	}
	static double addition() {
		System.out.println("enter a number ");
		//Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		System.out.println("enter b number ");
		int b=sc.nextInt();
		
		int sum=a+b;
		return sum;//return type values use for somewhere if we want
		
	}
	static float substraction() {
		System.out.println("enter a number ");
		int a=sc.nextInt();
		System.out.println("enter b number ");
		float b=sc.nextInt();
		
		float sub=b-a;
		return sub;
	}
	

}
