package com.operators;
//unary operators
//+ - ++     --
//pre or post increment /decrement
//++     
//--
public class TestOpDemo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=5;
		int b=6;
		
		System.out.println(a++);//5-->6
		System.out.println(++a);//7
		System.out.println(--a);//6
		System.out.println(++a);//7
		System.out.println(a++);//7-->8
		System.out.println(a--);//8--->7
		System.out.println(b++);//6-->7
		System.out.println(++b);//8
		System.out.println(--b);//7
		
		System.out.println("a value : " +a);//7
		System.out.println("a value : " +b);//7
		

	}

}
