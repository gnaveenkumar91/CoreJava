package com.java8features;

import java.util.function.Consumer;

//class Test12 implements Consumer<String> {
//	@Override
//	public void accept(String t) {
//		System.out.println(t.contains("h"));
//	}
//}

public class TestDemo12 {

	public static void main(String[] args) {
		System.out.println("main method started");
//		Consumer<String> c = new Test12();
//		c.accept("naveenh");
		Consumer<String> c=(s)->{
			System.out.println(s.toUpperCase());
		};
		c.accept("pandu");
		
		Consumer<String> c1 =
		        s -> System.out.println(s.length());

		c1.accept("Kavya");
		System.out.println("*******************");
		
		Consumer<Integer> c2 = n -> System.out.println(n * n);
		c2.accept(5);
		
		Consumer<String> c3 = s -> System.out.println(s.toUpperCase());
		Consumer<String> c4 = s -> System.out.println(s.length());
		c3.andThen(c4).accept("Java");
	}
}