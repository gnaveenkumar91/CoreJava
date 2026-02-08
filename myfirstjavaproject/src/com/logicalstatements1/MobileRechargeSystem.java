package com.logicalstatements1;

import java.util.Scanner;

public class MobileRechargeSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome to recharge plan");
		System.out.println("enter the 192 for option 1");
		System.out.println("enter the 329 for option 2");
		System.out.println("enter the 599 for option 3");
		System.out.println("enter the recharge pack");
		int a=sc.nextInt();
		switch(a) {
		case 192->System.out.println("validity upto 28 days,1.5 gb per day");
		case 329->System.out.println("validity upto 56 days,1.5 gb per day");
		case 599->System.out.println("validity upto 84 days,2 gb per day");
		default->System.out.println("no option to choose the pack");
		}

	}

}
