package com.java8features;

@FunctionalInterface
interface In1{
	void hello();
}


//class Test implements In1{
//
//	@Override
//	public void hello() {
//         System.out.println("hello");		
//	}
//	
//}



public class TestDemo1 {

	public static void main(String[] args) {
//		In1 t= new  Test();
//	t.hello();
		
		In1 t =() -> {
			System.out.println("hi");
		};
	
         t.hello();
	}

}
