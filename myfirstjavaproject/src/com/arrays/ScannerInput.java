package com.arrays;

import java.util.Scanner;

public class ScannerInput {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a size");
	    int size=sc.nextInt();
	    int num[]=new int[size];
	    
	    System.out.println("enter elements");
	    for(int i=0;i<num.length;i++) {
	    	  num[i]=sc.nextInt();
	    }
	    System.out.println("array elements are");
	    for(int i=0;i<num.length;i++) {
	    	System.out.print(num[i] + " ");
	    }
	}

}
