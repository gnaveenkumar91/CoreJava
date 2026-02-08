package com.languagefundamentalsmethods;
import java.util.Scanner;
//return type+no arguments
public class TestDemo6 {
	static double FirstYearMarks() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter firstyear marks");
		double fm1=sc.nextDouble();
		return fm1;
		
	}
	static double SecondYearMarks() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter Secondyear marks");
		double sm2=sc.nextDouble();
		return sm2;
		
	}
	static double ThirdYearMarks() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter Thirdyear marks");
		double tm3=sc.nextDouble();
		return tm3;
		
	}
	static double FourthYearMarks() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter Fourthyear marks");
		double fm4=sc.nextDouble();
		return fm4;
		
	}

	public static void main(String[] args) {
		System.out.println("main method");
		double fm1=FirstYearMarks();
		double sm2=SecondYearMarks();
		double tm3=ThirdYearMarks();
		double fm4=FourthYearMarks();
		System.out.println("total marks : " +(fm1+sm2+tm3+fm4)/4);
		

	}

}
