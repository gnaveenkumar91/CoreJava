package com.accessmodifiers01;//private
//private class TestDemo2{
//Illegal modifier for the class TestDemo2; only public, abstract,strictfp,default & final are permitted
//private interface Inf1{
	
//}Illegal modifier for the interface Inf1; only public & abstract are permitted
 public class TestDemo1 {
//	private class TestDemo{
//		
//	}
//	private TestDemo1() {
//		System.out.println("no arg constructor");
//	}
//<default> scope no arg constructor
// TestDemo1(){
//		 
//	 }
	 public TestDemo1(){
		 
	 }
	//instance block
	//we cannot give the private to the blocks.syntaxerror
	{
		System.out.println("instance block");
	}//static block
	 static {
		System.out.println("static blocks");
	}
	 //public data members
	 public int id3=9;
	public String name3="hmm";
	public void method3() {
		 System.out.println("method3 called");
	 }
	 
	//<default> data memmbers
		  int id2=7;
		  String name2="gill";
		 void method2() {
			 System.out.println("method2 called");
		 }
	 
	 
	 //private data memmbers
	 private int id1=4;
	 private String name1="pandu";
	 private void method1() {
		System.out.println("hello method1");
		}
	 
	 //protected data memmbers
	 protected int id4=73;
	 protected String name4="nani";
	 protected void method4() {
		System.out.println("hello method4");
	 }

	public static void main(String[] args) {
	System.out.println("main method");
	TestDemo1 t1=new TestDemo1();
	//access th private data within the class
	System.out.println(t1.id1);
	System.out.println(t1.name1);
	t1.method1();
	//access the <default> data within the class
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method2();
	//access the public data within the class
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();
		//access the protected data within the class
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method4();

	}

}
