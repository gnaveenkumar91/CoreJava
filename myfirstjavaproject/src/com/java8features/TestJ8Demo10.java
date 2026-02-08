package com.java8features;


import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TestJ8Demo10 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Supplier<Date> s2=() -> new Date();
		System.out.println(s2.get());
		
		Supplier<String> s1=() ->{
			return "Java 8 is more simple than Java";
		};
		System.out.println(s1.get());
		
		
		
		System.out.println("********************");
		Consumer<Integer> c1=(i) -> System.out.println(i*i*i);
		c1.accept(10);
		
		Consumer<String> c2=(i) ->System.out.println(i.toUpperCase());
		c2.accept("Good Morning Hyderabad");
		
		System.out.println("*******************");
		Function<String,Integer> f1=(s) -> s.length();
		System.out.println(f1.apply("javaissimple"));
		
		Function<String,String> f2=(s) ->s.toUpperCase();
		System.out.println(f2.apply("javaissimple"));
		
		Function<Integer,Integer> f3= i -> i*i;
		System.out.println(f3.apply(10));
		System.out.println(f3.apply(20));
		System.out.println(f3.apply(4));

		
		
		System.out.println("----------------------------");
		Predicate<String> p1 = s -> s.contains("h");
		System.out.println(p1.test("Srikanth"));
		System.out.println(p1.test("Naveen"));
		System.out.println(p1.test("Dhoni"));
		System.out.println(p1.test("Kohli"));

		System.out.println("*************************");

		Predicate<Integer> p2 = (i) -> i % 2 == 0;
		System.out.println(p2.test(100));
		System.out.println(p2.test(50));
		System.out.println(p2.test(9));
		System.out.println(p2.test(16));
	}

}
