package com.logicalstatements1.loops;

import java.util.Scanner;

//math table
//input:9 and 20
//output:
//9 * 1 = 9
public class TestLpDemo7 {

	void main() {
	System.out.println("main method");	 
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		System.out.println("up to where u want to print");
        int end=sc.nextInt();
        
        for(int i=1;i<=end;i++) {
        	System.out.println(n + " X " + i + " = " + n * i);
        }
	}

}
