package com.languagefundamentalsmethods;

//no return type+with arguments
public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("method started!!!");
		TestDemo2 t1 = new TestDemo2();
		t1.addition(10, 70);
		substraction(10, 20);

		multiplication(10, "A");
		division(10, 'u');
		modullo(17, 10);

	}

	void addition(int i, int j) {
		System.out.println("addition");
		System.out.println(i + j);
	}

	static void substraction(int i, int j) {
		System.out.println("substraction");
		System.out.println(i - j);
	}

	static void multiplication(int i, String j) {
		System.out.println("multiplication");
		System.out.println(i * 'J');
	}

	static void division(double i, char j) {
		System.out.println("division");
		System.out.println(i / j);
	}

	static void modullo(double d, float e) {
		System.out.println("modullo");
		System.out.println(d % e);
	}

}
