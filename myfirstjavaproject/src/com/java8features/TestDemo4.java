package com.java8features;

interface In4 {
	int division(float i, float j);
}

//class Test4 implements In4 {
//
//	@Override
//	public float division(float i, float j) {
//
//		return i / j;
//	}
//
//}

public class TestDemo4 {

	public static void main(String[] args) {
//		In4 t = new Test4();
//
//		System.out.println(t.division(90, 78));
		
		In4 t=(float x,float y) -> {
			return (int) (x/y);
			
		};
		System.out.println(t.division(67, 3));
	}

}
