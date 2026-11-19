package com.java8features;

import java.util.function.Supplier;

public class TestDemo14 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Supplier<String>str=() -> {
			String otp="";
			for(int i=0;i<6;i++) {
				otp=otp+(int) (Math.random()*10);
			}
			return otp;
		};
		System.out.println(str.get());
		

	}
}


