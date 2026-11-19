package com.arrays;

public class TestArrDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
         int[] arr= {10,34,12,45,78,90,8};
         int min=arr[0];//10
         int max=arr[0];//10
         
         for(int i=0;i<arr.length;i++) {
        	if(arr[i]<min) {
        		min=arr[i];
        	}else if(arr[i]>max) {
        		max=arr[i];
        	}
         }
//         for(int num:arr) {
//        	 if(num<min) {
//        		 min=num;
//        	 }else if(num>max) {
//        		 max=num;
//        	 }
//         }
         System.out.println("minimum element is " + min);
         System.out.println("maximum element is "+ max);
	}

}
