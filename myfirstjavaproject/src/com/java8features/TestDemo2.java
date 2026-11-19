package com.java8features;

interface In2{
	public abstract void hello();
}

//class  Test2 implements In2{

//	@Override
//	public void hello() {
//		System.out.println("Hello Hello 123");
//		
//	}
	
//}

public class TestDemo2 {

	public static void main(String[] args) {
//		In2 t=new Test2();
//		t.hello();
		In2 t=()->{
			System.out.println("Hello Hello 789");
		};
		t.hello();

	}

}
