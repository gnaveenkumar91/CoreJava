package com.stringhandling;

public class TestStrDemo15 {

	public static void main(String[] args) {
		String str = "srikanth";// 0 1 2 3 4 5 6 7
		System.out.println("reverse the string using StringBuffer");
		StringBuffer sb = new StringBuffer(str);
		System.out.println(sb.reverse());
		System.out.println("----------------");
		System.out.println("reverse the string using Stringuilder in real time");
		StringBuilder sb1 = new StringBuilder(str);
		System.out.println(sb1.reverse());

		System.out.println("******************");
		byte[] ab = str.getBytes();
		System.out.println("the reverse string:");
//		for (int i = ab.length - 1; i >= 0; i--) {
//			System.out.print((char) ab[i]);
//		}
		int start = 0;
		int end = ab.length - 1;
		int temp = 0;
		while (start < end) {
			temp = ab[start];
			ab[start] = ab[end];
			ab[end] = (byte) temp;
			start++;
			end--;
		}
		String rev = new String(ab);
		System.out.println(rev);
	}

}
