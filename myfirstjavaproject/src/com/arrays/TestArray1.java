package com.arrays;

public class TestArray1 {

	public static void main(String[] args) {
		System.out.println("---------int values--------");
		//declaration-->LHS
		int [] num;
		//creation-->RHS
		num=new int[3];
		//assignment
		num[0]=10;
		num[1]=20;
		num[2]=30;
		//representation
		for(int i=0;i<num.length;i++) {
			System.out.println(num[i]);
		}
		System.out.println("---------String values--------");
		String[] name=new String[3];
		name[0]="raju";
		name[1]="raju";
		for(int i=0;i<name.length;i++) {
			System.out.println(name[i]);
		}
		System.out.println("---------char values--------");
		char[] c=new char[3];
		c[0]=' ';
		c[1]='k';
		c[2]='m';
		char[] c1= {'n', ' ','k'};
		//System.out.println(c);
		
		for(int i=0;i<c.length;i++) {
			System.out.println(c[i]);
		}
		for(int i=0;i<c1.length;i++) {
			System.out.println(c1[i]);
		}
		System.out.println("---------bolean values--------");
		boolean[]b=new boolean[3];
		b[0]= true;
		b[1]=false;
		
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
			
		}
		System.out.println();
		System.out.println("---------byte values--------");
		byte[] b1=new byte[3];
		b1[0]=71;
		b1[1]=100;
		
		for(int i=0;i<b1.length;i++) {
			System.out.println(b1[i]);
		}
		System.out.println("--------short values---------");
		short[] s=new short[3];
		s[0]=9000;
		s[2]=98;
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i]);
		}
		System.out.println("---------long values-------");
		long[]l=new long[3];
		l[0]=9000000000000000090L;
		l[2]=89;
		for(int i=0;i<l.length;i++) {
			System.out.println(l[i]);
		}
		System.out.println("**********float values*********");
		float[] f= new float[3];
		f[0]=9000000000000.9F;
		f[1]=7;
		for(int i=0;i<f.length;i++) {
			System.out.println(f[i]);
		}
		

	}

}
