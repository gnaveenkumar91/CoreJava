package com.languagefundamentalsmethods;
import java.util.Scanner;
//return type+no arguments
public class TestDemo5 {
	static double getEmpSalary() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter salary");
		double sal=sc.nextDouble();
		return sal;
	}
	
	
	static double getEmpBonus() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter bonus");
		double bonus=sc.nextDouble();
		return bonus;
	}
	

	public static void main(String[] args) {
		double salary=getEmpSalary();
		double bonus=getEmpBonus();
		System.out.println("employee total salry : " +(salary+bonus));
		
			
		

	}
	

}
