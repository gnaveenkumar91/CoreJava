package com.languagefundamentals;

public class DataTypesDemo1 {
	//1 byte=8 bits =-128 to 127
	byte b=127;
	//type mismatches connot covert into int to byte
    byte b1=(byte) 256;//explicit type casting
	
	//type mismaatches connot covert into int to short
	short s=(short)32768;//32767;//explicit type casting
	
	//the literal 2147483648 of type int is out of range
	int i=(int)2147483648L;//2147483647;
	
	long l=9121817345L;
	
	float f=56.7654566788766676F;//3.4e^38
	double d=56.7654566788766676;//1.7e^308
	//32768 + 32767=65535
	//2 bytes
	char c='A';
	char c1='@';
	char c2='1';
	char c3=67;//ASCII CODE..>65=A,66=B...90=Z
	char c4='\u0046';//unicode
	
	
	boolean boo=false;
	
	public static void main(String[] args) {
		System.out.println("main method started");
		//whenever we create object then all instance data will be loading into the heap memory
		DataTypesDemo1 t1=new DataTypesDemo1();
		System.out.println(t1.b);
		System.out.println(t1.b1);
		System.out.println(t1.s);
		System.out.println(t1.i);
		System.out.println(t1.l);
		System.out.println(t1.f);
		System.out.println(t1.d);
		
		System.out.println("--------------------------");
		System.out.println(t1.c);
		System.out.println(t1.c1);
		System.out.println(t1.c2);
		System.out.println(t1.c3);
		System.out.println(t1.c4);
		System.out.println(t1.boo);
		
	

	}

}
