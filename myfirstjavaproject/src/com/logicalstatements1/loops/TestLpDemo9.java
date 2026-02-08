package com.logicalstatements1.loops;
//factorial of a given number using recursion
//recursion means  method is calling the same method 
//method calls itself to solve a problem.
import java.util.Scanner;

public class TestLpDemo9 {
	static int findFactorial(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n* findFactorial(n-1);
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int factorialNum=findFactorial(n);
		System.out.println(" factorial number " + factorialNum);
        sc.close();

	}

}
