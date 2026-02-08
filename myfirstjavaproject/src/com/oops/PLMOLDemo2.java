package com.oops;
//byte short int long float double
public class PLMOLDemo2 {
	void addition() {
		System.out.println("addition method called with no args");
	}
//	void addition(int i) {
//		System.out.println("addition method called with int args" +i);
//	}
//	void addition(float i) {
//		System.out.println("addition method called with float args" +i);
//	}
//	void addition(long i) {
//		System.out.println("addition method called with long args" +i);
//	}
//	void addition(int i,int j) {
//		System.out.println("addition method called int int args" +i);
//	}
//	void addition(float i,int j) {
//		System.out.println("addition method called float int args" +i);
//	}
//	void addition(int  i,float j) {
//		System.out.println("addition method called  int float args" +j);
//	}
	void addition(float i,float j) {
		System.out.println("addition method called float float args" +i);
	}
	void main() {
		System.out.println("main method");
		
       addition();
       addition(7,9);
//      addition(10,20);//The method addition(float, int) is ambiguous for the type PLMOLDemo2
	}

}
