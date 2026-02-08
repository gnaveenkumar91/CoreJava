package com.stringhandling;

public class TestStrBufferDemo34 {

	public static void main(String[] args) {
		String s1 = new String("Srikanth");
		s1.concat("Java");// immutable
		s1 = s1.concat("Java");
		System.out.println(s1);

		StringBuffer sb = new StringBuffer("Srikanth");
		sb.append("Java");
		sb.append(" is Simple");
        System.out.println(sb);// mutable
		
		StringBuilder sb1= new StringBuilder("Srikanth");
		sb1.append("Java");
		sb1.append(" is verySimple");
		System.out.println(sb1);

	}

}
