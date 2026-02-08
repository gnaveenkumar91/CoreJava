package com.languagefundamentalsmethods;
import java.util.Scanner;
//Scanner
public class TestDemo3 {
//	TestDemo3(){
//		//constructor
//	}
	void getFullName(String fname,String lname) {
		System.out.println("fullname " + fname + " "+lname);
		}
	void getAge(int age) {
		System.out.println("your age : " +age);
	}
	void getGenderDetails(char c) {
		System.out.println("gender info : " +c);
	}

	public static void main(String[] args) {
		System.out.println("main method");
		TestDemo3 t1=new TestDemo3();
		String s=new String();
//		String fn="nani";
//		String ln="pandu";
		//string
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a first-name : ");
		String fn=sc.next();
		
		System.out.println("enter a last-name : ");
		String ln=sc.next();
		//call by value
		t1.getFullName(fn,ln);
		//integer
		System.out.println("enter your age");
		int age=sc.nextInt();
		t1.getAge(age);
		//char
		System.out.println("enter gender");
		char c = sc.next().charAt(0); //***In Java, you cannot directly read a single character using Scanner with next(0)
		t1.getGenderDetails(c);
//		
	}

}
