package com.java8features;

import java.util.function.Function;

//class Test11 implements Function<String, Integer> {
//
//	@Override
//	public Integer apply(String s) {
//
//		return s.length();
//	}
//
//}

public class TestDemo11 {

	public static void main(String[] args) {
//		Function<String,Integer> f= new Test11();
//		System.out.println(f.apply("Naveen"));
		
		Function<String,Integer> f1=(s)->{
			return s.length();
		};
		System.out.println(f1.apply("HeloHello12345"));
        System.out.println("-------------------");
        Function<String, String> f2=(s)->{
        	return s.toUpperCase();
        };
        System.out.println(f2.apply("HelloNaveen"));
        
        System.out.println("++++++++++++++++++++++");
        Function<Integer,Integer> f3= (n)->{
        	return n%3;
        };
        System.out.println(f3.apply(10));
        System.out.println("------------------------");
        Function<Integer,Integer> f4= i -> i*i;
		System.out.println(f4.apply(10));
		System.out.println(f4.apply(20));
		System.out.println(f4.apply(4));
		
		
		System.out.println("++++++++++++++++");
		Function<Integer, Integer> f5 = x -> x * 2;
		Function<Integer, Integer> f6 = x -> x + 3;

		System.out.println(f5.andThen(f6).apply(5));
		System.out.println(f5.compose(f6).apply(5));
	}

}
