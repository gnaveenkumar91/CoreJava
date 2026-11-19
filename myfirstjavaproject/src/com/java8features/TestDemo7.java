package com.java8features;
@FunctionalInterface
interface In7{
	void hello7();
}

@FunctionalInterface
interface In8 extends In7{
	//void  hello8();
}


public class TestDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In8 t=() ->{
			System.out.println("ARE CHADVUKONDI RA BABU");
		};
		t.hello7();
	}

}
