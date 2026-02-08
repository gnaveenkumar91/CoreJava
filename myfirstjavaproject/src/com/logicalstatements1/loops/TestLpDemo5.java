package com.logicalstatements1.loops;

import java.util.Scanner;


public class TestLpDemo5 {
	static void findFactor(int num) {
		System.out.println("find factors");
		
		for(int i=1;i<=num/2;i++) {
			if(num%i==0) {
				System.out.print(i + " ");
				
			}
		}
		System.out.println(num);
		
	}

 void main() {
	 System.out.println("main method");
	 Scanner sc=new Scanner(System.in);
	 System.out.println("enter a number");
	 int n=sc.nextInt();
	 findFactor(n);
	}

}
