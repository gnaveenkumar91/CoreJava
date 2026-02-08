package com.logicalstatements1.loops;
//perfect number-->
import java.util.Scanner;

public class Perfect {
	static boolean isPerfect(int n) {
		 boolean stutas=false;
		 int sum=0;
		 for(int j=1;j<=n/2;j++) {
			 if(n%j==0) {
				 sum=sum+j;
			 }
		 }
		 if(sum==n) {
			 stutas=true;
		 }
		return stutas;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(isPerfect(i)) {
				System.out.println(i + " ");
			}
		}

	}

}
