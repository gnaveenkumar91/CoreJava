package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class DoWhile2 {

	void main() {
		System.out.println("main method started");
		String yn = "";
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter a number");
			int n1 = sc.nextInt();

			System.out.println("enter a number");
			int n2 = sc.nextInt();

			System.out.println("enter a symbol");
			String symb = sc.next();

			switch (symb) {
			case "+" -> System.out.println("sum : " + (n1 + n2));
			case "-" -> System.out.println("sub : " + (n1 - n2));
			case "*" -> System.out.println("prod : " + (n1 * n2));
			case "/" -> System.out.println("div : " + (n1 / n2));
			case "%" -> System.out.println("mod : " + (n1 % n2));
			default -> System.out.println("invalid symbol");
			}
			System.out.println("do u want to continue..?click y for yes n for no :");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("Y"));

	}

}
