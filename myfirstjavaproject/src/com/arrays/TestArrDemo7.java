package com.arrays;

import java.util.Scanner;

//read the elements from scanner
public class TestArrDemo7 {

	public static void main(String[] args) {
       System.out.println("main metho started");
       Scanner sc=new Scanner(System.in);
       System.out.println("enter array size");
       int size=sc.nextInt();
       int[] arr=new int[size];
       
       System.out.println("enter elements");
       for(int i=0;i<size;i++) {
    	   arr[i]=sc.nextInt();
       }
       System.out.println("array representation");
       for(int i=0;i<size;i++) {
    	   System.out.print(arr[i]);
       }
       
//       for(int n:arr) {
//    	   System.out.print(n);
//       }
       
	}

}
