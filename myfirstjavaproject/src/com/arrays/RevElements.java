package com.arrays;

public class RevElements {

	public static void main(String[] args) {
		int[] arr = {12, 305, 44, 9};
		
	
		for(int i=0;i<arr.length;i++) {
			int n=arr[i];
			int rem;
			int rev=0;
			while(n>0) {
				rem=n%10;
				n=n/10;
				rev=rev*10+rem;
				
			}
			System.out.println(rev);	
		}

	}

}
