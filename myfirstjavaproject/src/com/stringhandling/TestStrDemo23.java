package com.stringhandling;

public class TestStrDemo23 {

	public static void main(String[] args) {
		String str1 = "srikanth";
		String str2 = "java";
		String str3 = "Vcube";
		String str4 = "Java is Simple";
		
		String nstr=String.join("-", str1,str2,str3,str4,"Hello Golla","good morning");
        System.out.println(nstr);
	}

}
