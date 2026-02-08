package com.logicalstatements1;

import java.util.Scanner;

public class TestSwitchCase2Demo10 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n1=sc.nextInt();
		
		System.out.println("enter another number");
		int n2=sc.nextInt();
		
		System.out.println("enter symbols + - * % /");
		String sym=sc.next();
//Cannot switch on a value of type double. Only convertible int values, strings or enum variables are permitted		
		System.out.println("enter weight");
//		double weight=sc.nextDouble();
//		switch(weight) {
//		
//		}
		
		switch (sym) {
		//multiple numbers we need to use curly braces
		case "+","add" ->{
			System.out.println("addition of two num :");
			System.out.println(n1+n2);
		}
		case "-","sub" ->System.out.println("sub : " +(n1-n2));
		case "*","mul" ->System.out.println("mul : " +(n1*n2));
		case "%","mod" ->System.out.println("rem : " +(n1%n2));
		case "/","div" ->System.out.println("quet : " +(n1/n2));
		default ->System.out.println("invalid");
		}

	}

}
