package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo28 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String str = sc.nextLine();

		str = str.toLowerCase();

		char[] ach = str.toCharArray();

		int letterCount = 0;
		int digitCount = 0;
		int specialCharCount = 0;
		int vowelsCount = 0;
		int consonantCount = 0;

		for (char c : ach) {

			switch (c) {
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
				vowelsCount++;
				break;
			default:
				consonantCount++;

			}

//            if (Character.isLetter(c)) {
//                letterCount++;
//
//                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
//                    vowelsCount++;
//                } else {
//                    consonantCount++;
//                }
//
//            } else if (Character.isDigit(c)) {
//                digitCount++;
//
//            } else {
//                specialCharCount++;
//            }
		}

		System.out.println("letter count : " + letterCount);
		System.out.println("vowels count : " + vowelsCount);
		System.out.println("consonants count : " + consonantCount);
		System.out.println("digit count : " + digitCount);
		System.out.println("special character count : " + specialCharCount);
	}
}
