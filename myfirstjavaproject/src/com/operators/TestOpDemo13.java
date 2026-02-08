package com.operators;

import java.util.Scanner;

public class TestOpDemo13 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ur name1: ");
		String name1=sc.nextLine();
		
		System.out.println("enter ur name2: ");
		String name2=sc.nextLine();
		
		String strMax=((name1.length() > name2.length() )? name1 :name2);
		System.out.println("string max " + strMax);


	}

}
