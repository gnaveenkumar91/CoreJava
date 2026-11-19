package com.java8features;
interface In5{
	String disp(String s);
	
}


//class Test5 implements In5{
//
//	@Override
//	public String disp(String s) {
//		
//		return s.toUpperCase();
//	}
//	
//}
public class TestDemo5 {

	public static void main(String[] args) {
		System.out.println("main method strated");
//		In5 t= new Test5();
//		
//		System.out.println(t.disp("RamaChandraPrabhu"));
		
		
		In5 t=(String s)->s.toUpperCase();
		System.out.println(t.disp("SeethaRamaSwami"));
		
		
	}

}
