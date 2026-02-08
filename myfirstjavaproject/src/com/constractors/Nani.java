package com.constractors;

//public class A {
//	A(){
//		this(10);
//		System.out.println("a defult");
//	}
//	A(int x){
//		super();
//		System.out.println("A prameter : " +x);
//	}
//
//	public static void main(String[] args) {
//		new A();//OUTPUT:A prameter : 10
//		//a defult
//
//	}
//
//}

//public class Test{
//	Test(int a,double b){
//		System.out.println("int-double");
//	}
//	Test(double a,int b){
//		System.out.println("double-int");
//	}
//	public static void main(String[] args) {
//		Test t=new Test(10,20);//The constructor Test(int, double) is ambiguous
//	}
//}
//

//public class A1{
//	A1(){
//		A1 a=new A1();
//	}
//	public static void main(String[] args) {
//		A1 t=new A1();
//	}
//}//StackOverflowError

//class A{
//	A(){
//		this(10);
//		System.out.println("A defaut");
//	}
//	A(int x){
//		//Java Rule:

//A constructor’s first statement must be either this(...) or super(...).
//
//You cannot use both, and you cannot place one after the other.
//		super();
//this();
//		
//		System.out.println("A paarameter " +x);
//	}
//	public static void main(String[] args) {
//		A a=new A();
//	}
	
//}// error

//class Nani{
//	Nani(){
//		this(5);
//		System.out.println("no rg cons");
//	}
//	Nani(int x){
//		this("java");
//		System.out.println("int cons "+x);
//		
//	}
//	Nani(String s){
//		System.out.println("string "+s);
//	}
//	public static void main(String[] args) {
//		Nani obj=new Nani();
//		
//	}
//}
//}string java
//int cons 5
//no rg cons

 
