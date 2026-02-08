package com.logicalstatements1.loops;

import java.util.Scanner;

//prime num 1 t0 100
public class TestLPDemo13 {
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
		System.out.println("enter a num");
		int n=s.nextInt();
		
		for(int i=100;i<=n;i++) {
			if(isPrime(i)) {
				System.out.println(i + " ");
			}
		}

	}
	
    
}
