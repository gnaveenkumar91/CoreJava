package com.arrays;

public class AddAlt {

	public static void main(String[] args) {
		int[]arr= {10,20,30,40,50,60,70,80};
         for(int i=0;i<arr.length-2;i++) {
        	 int sum=arr[i]+arr[i+2];
        	 System.out.print(sum+" ");//40 60 80 100 120 140 
         }
		

	}

}
