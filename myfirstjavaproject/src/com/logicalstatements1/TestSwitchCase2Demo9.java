package com.logicalstatements1;

import java.util.Scanner;

public class TestSwitchCase2Demo9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter jersey number : ");
		int jno=sc.nextInt();
		switch(jno) {
		case 4 ->System.out.println("abishek sharma");
		case 72 ->System.out.println("tilak varma");
			
	    case 77 ->System.out.println("shubman gill");
			
		default ->System.out.println("unknow");
			
		}

	}

}
