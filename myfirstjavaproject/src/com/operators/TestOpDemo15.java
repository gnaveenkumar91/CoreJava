package com.operators;
//instance of operators and keyword--->to check the object reference
public class TestOpDemo15 {

	public static void main(String[] args) {
		Integer i1=10;
		String name="nani";
		System.out.println(name instanceof String);
		System.out.println(name instanceof Object);
		
		System.out.println("---------------------------");
		System.out.println(i1 instanceof Integer);//true
		System.out.println(i1 instanceof Number);//true
		System.out.println(i1 instanceof Object);//true
		//System.out.println(i1 instanceof String);Incompatible conditional operand types Integer and String
		System.out.println("------------------------");
		System.out.println(null instanceof Integer);//false
		System.out.println(null instanceof String);//false
	}

}
