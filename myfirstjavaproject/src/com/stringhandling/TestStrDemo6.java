package com.stringhandling;

public class TestStrDemo6  {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestStrDemo6 t= new TestStrDemo6();
		System.out.println(t.toString());
		
		int[]a= {1,2,3};
		System.out.println(a);//addrees of obj
		//string is collection characters or array of characters  
		char[] ch= {'A','P','P'};
		System.out.println(ch);
		
		
		String s=new String();
		System.out.println(s.toString());//emply line
        System.out.println("main method ended");
	}

}
