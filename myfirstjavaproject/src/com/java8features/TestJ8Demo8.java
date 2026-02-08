package com.java8features;

//Anonymosinnerclasses implements interfaces vs LambdaExpressions

interface TestIn8{
	void hello();
}

interface TestIn7 {
	void show();
	//void display();
}

public class TestJ8Demo8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestIn8 t8=() ->System.out.println("Hello");
		t8.hello();
//		TestIn7 t= new TestIn7(){ //with innerclasses we cn write no of methods but with LAmbDA WE CAN WRIRE ONLY ONE METHOD
//
//			@Override
//			public void show() {
//				System.out.println("Anonymos inner classes");
//			}
//
//			@Override
//			public void display() {
//				System.out.println("display method called");
//			}
//		};
		TestIn7 t = () -> {
			System.out.println("Anonymos inner classes");
		};
		
		t.show();
		//t.display();
	}

}

