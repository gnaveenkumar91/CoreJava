package com.languagefundamentals;//...>identifiers13
public class TestDemo_1 {
    int roll_No=567;
	String name="naveen";

	public static void main(String[] args) {
		System.out.println("main method started!");
		TestDemo_1 t=new TestDemo_1();
		System.out.println(t.roll_No);
		System.out.println(t.name);
		t.method1();
		System.out.println("main method ended!");
		
	

	}
	void method1() {
		System.out.println("method1 called");
	}

}
