package com.languagefundamentals;

public class Literals1 {
	boolean Biryani=true;
	
	char c='a';
	char c1=65;
	char c2='\u0045';
	
	int i=199;//decimal
	
	int i1=0123;//octal
	
	int i2=0x45;//hexadecimal
	
	int i3=0x45a;
	
	float f1=0123;
	float f2=0xabc;
	float f3=0x123;
	
	String s1="naveen";
	String s2=new String("naveen");
	String s3="";
	
	

	public static void main(String[] args) {
		
		//null literal
		System.out.println("null literal");
		String s=null;
		s=new String();
		System.out.println(s);
		//boolean literal
		System.out.println("boolean literal");
		Literals1 l1=new Literals1();
		System.out.println(l1.Biryani);
		//char literals
		System.out.println("char literals");
		System.out.println(l1.c);
		System.out.println(l1.c1);
		System.out.println(l1.c2);
		 //integral literals
		System.out.println("integral literals");
		System.out.println(l1.i);//decimal data//199
		System.out.println(l1.i1);//octal data//83
		System.out.println(l1.i2);////hexadecimal
		System.out.println(l1.i3);//1114
		//floating data
		System.out.println("floating data");
		System.out.println(l1.f1);
		System.out.println(l1.f2);
		System.out.println(l1.f3);
		
		//String data
		System.out.println("String data");
		System.out.println(l1.s1);
		System.out.println(l1.s3);
		System.out.println(l1.s2);
		

	}

}
