package com.stringhandling;

import java.util.Scanner;

public class VowelCon {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String s = sc.next();
		s=s.toLowerCase();
		 char[] ch=s.toCharArray();
		 int vowel=0;
		 int Const=0;
		 for(char c:ch) {
			 if(c >= 'a' && c <= 'z') {
				 if(c=='a' || c=='e' || c=='i' ||c=='o' || c=='u') {
					vowel++;
				 }else {
					 Const++;
				 }
			 }else {
				
			 }
			 
		 }
		 System.out.println("vowels are " +vowel);
		 System.out.println("Consts are " +Const);
		
	}

}
