package com.stringhandling;

public class TestStrBufferDemo37 {

	public static void main(String[] args) {
		StringBuffer sb1=new StringBuffer("Srikanth");
		System.out.println(sb1.delete(0, 2));//ikanth
        System.out.println(sb1.deleteCharAt(0));//kanth
        System.out.println(sb1);//kanth
        
        System.out.println(sb1.reverse());
        
        System.out.println("*******************");
		StringBuffer sb2=new StringBuffer();
		sb2.ensureCapacity(10);
		System.out.println(sb2.capacity());//16
		
		
		
		StringBuffer sb3=new StringBuffer();
		sb3.ensureCapacity(100);
		System.out.println(sb3.capacity());
	}

}
