package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class ReversePalindromeMethod {
	static boolean findPalindromeNum(int n,int reverse) {
		if(n==reverse) {
			return true;
		}
		return false;
	}
	
	 static int findRevereNum(int n){
		int reverse=0;
		int r=0;
		while(n!=0) {
			r=n%10;
			n=n/10;
			reverse= reverse*10+r;
		}
		return reverse;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//123
		int n=sc.nextInt();
		int reverse=findRevereNum(n);
		System.out.println("reverse number " + reverse);
		boolean status=findPalindromeNum(n,reverse);
	    
		
      if(status) {
    	  System.out.println("palidrome");
    	  
      }
      else {
    	  System.out.println("not");
      }
	}

}
