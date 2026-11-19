package com.java8features;

//class  Test6 implements Runnable{

//	@Override
//	public void run() {
//		for(int i=0;i<=10;i++) {
//			System.out.println("run : " + i);
//		}
//		
//	}
	
//}



public class TestDemo6 {

	public static void main(String[] args) {
		System.out.println("main methos started");
		
//		Runnable r= new Test6();
//		Thread t= new Thread(r);
//		t.start();
		
		Runnable r=() ->{
			for(int i=0;i<=10;i++) {
				System.out.println("run : " +i);
			}
				
		};
		Thread t= new Thread(r);
		t.start();
		
		for(int i=11;i<=22;i++) {
			System.out.println("main : " +i);
		}

	}

}
