package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class PrimeWithCharacter {
	static boolean isPrime(int n) {
		boolean stutas=true;
		if(n==1) {
			stutas=false;
		}
		else {
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					stutas=false;
					break;
				}
			}
		}
		return stutas;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		//System.out.println("enter a num");
		//int n=s.nextInt();
		char c='A';
		
		
		for(int i=2;i<=26;i++) {
			c++;
			if(isPrime(i)) {
				System.out.println(i + " " +c);
			}
		}

	}
	
    
}

