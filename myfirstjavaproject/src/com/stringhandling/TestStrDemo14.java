package com.stringhandling;

import java.util.Scanner;

//equals vs equalsIgnoreCase
public class TestStrDemo14 {

	public static void main(String[] args) {
		System.out.println("w elcome to Vcube Login page");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a username :");
		String uname = sc.next();

		System.out.println("enter ur password");
		String password = sc.next();

		if (uname.equalsIgnoreCase("admin") && password.equals("Admin12345")) {
			System.out.println("Welcome to ome page " + uname);
		} else {
			System.out.println("invalid user creadetiolas");
		}

	}

}
