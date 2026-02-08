package com.stringhandling;

public class TestStrBufferDemo35 {

	public static void main(String[] args) {
		
		StringBuffer sb=new StringBuffer();
		System.out.println(sb.length());//0
		System.out.println(sb.capacity());//16
		
		StringBuffer sb1=new StringBuffer("Srikanth");
		System.out.println(sb1.length());//8
		System.out.println(sb1.capacity());//16+8=24

		
		StringBuffer sb3=new StringBuffer();
		sb3.append("Srikanth");
		System.out.println(sb3.length());//8
		System.out.println(sb3.capacity());//16
		
		StringBuffer sb4=new StringBuffer();
		sb4.append("SrikanthSrikanth");
		System.out.println(sb4.length());//16
		System.out.println(sb4.capacity());//16
		
		StringBuffer sb5=new StringBuffer();
		sb5.append("SrikanthSrikanthS");
		System.out.println(sb5.length());//17
		System.out.println(sb5.capacity());//16*2+2=34(current capacity *2 +2)
	
		StringBuffer sb6=new StringBuffer();
		sb6.append("SrikanthSrikanthSrikanthSrikanthSr");
		System.out.println(sb6.length());//34
		System.out.println(sb6.capacity());//34
		
		StringBuffer sb7=new StringBuffer();
		sb7.append("SrikanthSrikanthSrikanthSrikanthSri");
		System.out.println(sb7.length());//35
		System.out.println(sb7.capacity());//35
		
		StringBuffer sb8=new StringBuffer();
		sb8.append("SrikanthSrikanthSrikanthSrikanthSri");
		sb8.append("Kanth");
		System.out.println(sb8.length());//40
		System.out.println(sb8.capacity());//35*2+2=72
		
		StringBuffer sb9=new StringBuffer();
		sb9.append("SrikanthSrikanthSrikanthSrikanthSri");
		sb9.append("KanthSrikanthSrikanthSrikanthSrikanthSrikanth");//80
		sb9.append("S");//80*2+2
		System.out.println(sb9.length());//81
		System.out.println(sb9.capacity());//80*2+2=162
		
	}

}
