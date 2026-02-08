package com.languagefundamentals;

import java.math.BigInteger;
import java.math.BigDecimal;

class  Dog{
	String name="puppy";//user defined datatype
	
}

public class DataTypes2 {
	 String str="naveen";
	 String str1=new String("raju");
	 BigInteger bi1=new  BigInteger("121");//predefined data types
	 BigInteger bi2=new  BigInteger("111");
	 BigDecimal bd1=new BigDecimal("111");
	 BigDecimal bd2=new BigDecimal("111");
	 
	 
	 Dog dog=new Dog();
	
	 
	
	//Auto-boxing
	 //converting premitive data to wrapper object data types is called "auto-boxing"
	 //converting wrapper object data types to premitive data types is called "auto-unboxing"
	 Byte b=10;//10-->premitive value
	 byte b2=b;//b-->wrapper object
	 
	 Short s=100;
	 
	 Integer i=256;
	 Long l=123456789L;
	 
	 Character c='a';
	 Boolean b1=true;
	 
	 Float f;
	 Double d;

	

	public static void main(String[] args) {
		
		DataTypes2 t= new DataTypes2();
		
		System.out.println("****predifined-Wrapper object data types*******");
		
		System.out.println("Byte value : " + t.b);
		System.out.println("byte value : " + t.b2);
		System.out.println(t.s);
		System.out.println(t.i);
		System.out.println(t.l);
		
		System.out.println(t.c);
		System.out.println(t.b1);
		
		System.out.println(t.f);
		System.out.println(t.d);
		
		System.out.println("****Predefined& user defined data types*******");
		System.out.println(t.str);
		System.out.println(t.str1);
		System.out.println(t.dog);
		
		System.out.println("****BigInteger Data******");
		System.out.println(t.bi1);
		System.out.println(t.bi2);
		
		//System.out.println(t.bi1+t.bi2);//CE
		System.out.println(t.bi1.add(t.bi2));

		System.out.println(t.bi1.multiply(t.bi2));
		
		
		System.out.println("*****BigDecimaldata******");
		System.out.println(t.bd1);
		System.out.println(t.bd2);

		System.out.println(t.bd1.add(t.bd2));
		System.out.println(t.bd1.multiply(t.bd2));
		
		
		System.out.println(t.dog.name);
	}
}




