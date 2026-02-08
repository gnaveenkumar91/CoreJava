package com.labpractice;

public class TestDemoOp1 {

	public static void main(String[] args) {
		int x = 5, y = 10;
		   int z = x++ + --y + ++x - y--;
		   System.out.println(z);
		   
		   
		   int a = 2, b = 3;
		   int c = a++ + b++ + ++a + ++b;
		   System.out.println("a = " + a + ", b = " + b + ", c = " + c);
		   
		   int p = 2, q = 3, r = 4;
		   int s = p++ * --q + ++r - q-- * ++p;
		   System.out.println("p = " + p + ", q = " + q + ", r = " + r + ", s = " + s);




	}

}
