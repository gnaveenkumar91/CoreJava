package com.stringhandling;

public class TestStrDemo29 {

	public static void main(String[] args) {
		String s="        Good morning Have a nice day "          ;
		System.out.println(s);
		System.out.println(s.trim());
		
		String s1="    Srikanth java in Vcube Sofware Solution      ";
		
		System.out.println(s1.replace('i', 'e'));
		System.out.println(s1.replace("So", "Soooooooooo"));
		
		System.out.println(s1.replaceAll("So", "hooooooo"));
		
		String s2="Mock inetrviews 12345are the Game changers at  50072";
		System.out.println(s2.replaceAll("\\d", "a"));
		
		String s3="weekly tests are manditory";
		System.out.println(s3.replaceAll("\\s", ""));
	
		String s4="Good morning naveen kumar";
		System.out.println(s4.replaceFirst("Good", "super"));
		
		
	}

}
