package com.labpractice;

import java.util.Scanner;

public class Demo1 {

 void main() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int k=sc.nextInt();
		
		int evencount=0;
		for(int a=2;a<=k;a=a+2) {
			if(evencount%2==0) {
				System.out.println(a+" ");
			}
			 evencount++; 
		}
		int oddcount=0;
		for(int a=1;a<=k;a=a+2) {
			if(oddcount%2==0) {
				System.out.println(a+" ");
			}
			oddcount++;
		}

	}

}
