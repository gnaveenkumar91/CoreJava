package com.java8features;

interface In3{
	void multiplication();
	
}


//class Test3 implements In3{

//	@Override
//	public void multiplication() {
//		int a=100;
//		int b=2;
//		int c= a*b;
//		System.out.println(c);
//		
//	}
	
//}
public class TestDemo3 {

	public static void main(String[] args) {
//          In3 t= new Test3();
//          t.multiplication();
		In3 t= () ->{
			int a=100;
		    int b=9;
		    int c= a*b;
		    System.out.println(c);
		};
		t.multiplication();
          
	}

}
