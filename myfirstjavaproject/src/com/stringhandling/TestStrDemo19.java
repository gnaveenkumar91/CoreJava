package com.stringhandling;

public class TestStrDemo19 {

	public static void main(String[] args) {
	String str="Srikanth Java insta Srikanth Java insta";
	System.out.println(str.indexOf('a'));//4
	System.out.println(str.indexOf('a',str.indexOf('a')+1));//10
    System.out.println(str.indexOf('a',str.indexOf('a',str.indexOf('a')+1)+1));//12
	System.out.println(str.indexOf('a',str.indexOf('a',str.indexOf('a',str.indexOf('a')+1)+1)+1));//18
	
	System.out.println(str.indexOf("ant"));
	System.out.println(str.indexOf("ant",str.indexOf("ant")+1));//24
	
	}
	

}
