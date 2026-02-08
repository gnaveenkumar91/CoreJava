package com.arrays;

public class MissingElement {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 6, 7, 8 };
		int n=num.length+1;
		int n1=n*(n+1)/2;	
		int mis=0;
		int sum=0;
//		for(int a:num) {
//			sum+=a;
//			//System.out.println(a);
//			
//		}
		for(int i=0;i<num.length;i++) {
			sum=sum+num[i];
		}
		mis=n1-sum;
		System.out.println("missing num " + mis);

	}
}
