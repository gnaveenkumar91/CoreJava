package com.exceptionhandling;
//ArrayIndexOutOfBoundsException
public class TestEx7 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] a=new int[4];//0 1 2 3
		try {
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.err.println("in catch");
			System.err.println(e.toString());
			
		}for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
		
		
		System.out.println("main method ended");

	}

}
